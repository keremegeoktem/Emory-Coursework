# hw3_challenge.py
"""
THIS HOMEWORK IS MY OWN WORK, WRITTEN WITHOUT COPYING FROM OTHER STUDENTS
OR DIRECTLY FROM LARGE LANGUAGE MODELS SUCH AS CHATGPT.
Any collaboration or external resources have been properly acknowledged.
<<<
np.column.stack: https://www.w3resource.com/numpy/manipulation/column-stack.php
solvers (liblinear vs. saga): https://medium.com/@arnavr/scikit-learn-solvers-explained-780a17bc322d
stratified k fold: https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.StratifiedKFold.html
Logistic regression (already used it in main but wanted to see what I could change it to so I guess I used it): https://scikit-learn.org/stable/modules/generated/sklearn.linear_model.LogisticRegression.html
numpy logspace: https://numpy.org/doc/2.1/reference/generated/numpy.logspace.html

>>>
/* Kerem Ege Oktem */
"""
import numpy as np
import pandas as pd
from tqdm import tqdm
from joblib import Parallel, delayed

from sklearn.linear_model import LogisticRegression
from sklearn.preprocessing import MinMaxScaler
from sklearn.model_selection import StratifiedKFold
from sklearn import metrics
from sklearn.metrics import roc_auc_score, f1_score, confusion_matrix
import hw3_main
from helper import *

def generate_feature_vector_challenge(df):
    static_variables = config['static']
    timeseries_variables = config['timeseries']
    feature_dict = {}

    for variable in static_variables:
        sub = df[df['Variable'] == variable]
        if sub.empty:
            feature_dict[variable] = np.nan
        else:
            value = sub['Value'].iloc[0]
            if value == -1:
                feature_dict[variable] = np.nan
            else:
                feature_dict[variable] = value
    
    for variable in timeseries_variables:
        sub2 = df[df['Variable'] == variable]

        if sub2.empty:
            feature_dict[f"mean_{variable}"] = np.nan
            feature_dict[f"min_{variable}"] = np.nan
            feature_dict[f"max_{variable}"] = np.nan
            feature_dict[f"std_{variable}"] = np.nan
        else:
            value = sub2['Value'].values
            feature_dict[f"mean_{variable}"] = np.mean(value)
            feature_dict[f"min_{variable}"] = np.min(value)
            feature_dict[f"max_{variable}"] = np.max(value)

            if value.size >= 2:
                feature_dict[f"std_{variable}"] = np.std(value,ddof=1)
            else:
                feature_dict[f"std_{variable}"] = np.nan
    return feature_dict

def impute_missing_values_challenge(X):
    threshold = 0.3
    new_cols = []
    N,d = X.shape
    for column in range(d):
        col = X[:, column]
        mean_of_col = np.nanmean(X[:,column])
        if np.isnan(mean_of_col):
            mean_of_col = 0
        missing_rate = np.mean(np.isnan(X[:, column]))

        if missing_rate > threshold:
            missing_indicator = np.isnan(col).astype(int)
            new_cols.append(missing_indicator)
        mask = np.isnan(col)
        X[mask, column] = mean_of_col
    
    if new_cols:
        X = np.column_stack([X] + new_cols)            
    return X

def normalize_feature_matrix_challenge(X, feature_names):
    N, d = X.shape
    orig_d = len(feature_names)
    categorical_vars = {'Gender', 'ICUType'} 

    for column in range(d):
        if column >= orig_d:
            continue

        name = feature_names[column]
        if name in categorical_vars:
            continue

        col_min = np.min(X[:, column])
        col_max = np.max(X[:, column])
        if col_max == col_min:
            continue

        for row in range(N):
            X[row, column] = (X[row, column] - col_min) / (col_max - col_min)

    return X

def performance(clf, X, y_true, metric='accuracy'):
    """
    Calculates the performance metric as evaluated on the true labels
    y_true versus the predicted scores from clf and X.
    Input:
        clf: an instance of sklearn estimator
        X : (N,d) np.array containing features
        y_true: (N,) np.array containing true labels
        metric: string specifying the performance metric (default='accuracy'
                 other options: 'precision', 'sensitivity', 'specificity', 
                'f1-score', 'auroc', and 'auprc')
    Returns:
        the performance measure as a float
    """
    # TODO: Implement this function
    y_pred = clf.predict(X)
    y_score = clf.decision_function(X)
    if metric == 'accuracy':
        score = metrics.accuracy_score(y_true, y_pred)
    elif metric == 'precision':
        score = metrics.precision_score(y_true,y_pred,pos_label=1)
    elif metric == 'sensitivity':
        score = metrics.recall_score(y_true,y_pred,pos_label=1)
    elif metric == 'specificity':
        matrix = metrics.confusion_matrix(y_true,y_pred,labels=[-1,1])
        tn = matrix[0,0]
        fp = matrix[0,1]
        score = tn/(tn + fp)
    elif metric == 'f1_score':
        score = metrics.f1_score(y_true,y_pred,pos_label=1)
    elif metric == 'auroc':
        score = metrics.roc_auc_score(y_true,y_score)
    elif metric == 'auprc':
        score = metrics.average_precision_score(y_true,y_score)

    return score


def cv_performance(clf, X, y, k=5, metric='accuracy'):
    """
    Splits the data X and the labels y into k folds.
    Then, for each fold i in 1...k,
        Train a classifier on all the data except the i-th fold, and test on the i-th fold.
        Calculate the performance of the classifier and save the result.
    In the end, return the average performance across the k folds.
    Input:
        clf: an instance of sklearn estimator
        X: (N,d) array of feature vectors, where n is the number of examples
           and d is the number of features
        y: (N,) array of binary labels {1,-1}
        k: an int specifying the number of folds (default=5)
        metric: string specifying the performance metric (default='accuracy'
             other options: 'precision', 'sensitivity', 'specificity', 
                'f1-score', 'auroc', and 'auprc')
    Returns:
        average cross-validation performance across the k folds as a float
    """
    # TODO: Implement this function
    skf = StratifiedKFold(n_splits=k, shuffle=True, random_state=3)
    scores = []
    # For each split in the k folds...
    for train, val in skf.split(X,y):
        # Split the data into training and validation sets...
        X_train, y_train, X_val, y_val = X[train], y[train], X[val], y[val]
        # Fit the data to the training data...
        clf.fit(X_train,y_train)
        # And test on the ith fold.
        score = performance(clf,X_val,y_val,metric)
        scores.append(score)
    # Return the average performance across all fold splits.
    return np.array(scores).mean()


def select_C(X, y, C_range=[], penalty='l2', k=5, metric='accuracy'):
    """
    Sweeps different C hyperparameters of a logistic regression classifier,
    calculates the k-fold CV performance for each setting on dataset (X, y),
    and return the best C.
    Input:
        X: (N,d) array of feature vectors, where N is the number of examples
            and d is the number of features
        y: (N,) array of binary labels {1,-1}
        k: int specifying the number of folds for cross-validation (default=5)
        metric: string specifying the performance metric (default='accuracy',
             other options: 'precision', 'sensitivity', 'specificity', 
                'f1-score', 'auroc', and 'auprc')
        penalty: whether to use 'l1' or 'l2' regularization (default='l2')
        C_range: a list of hyperparameter C values to be searched over
    Returns:
        the C value for a logistic regression classifier that maximizes
        the average 5-fold CV performance.
    """
    print("{}-regularized Logistic Regression "
          "Hyperparameter Selection based on {}:".format(penalty.upper(), metric))
    scores = []
    # Iterate over all of the given C range...
    for C in C_range:
        # Calculate the average performance on k-fold cross-validation
        clf = LogisticRegression(penalty='l1', C=C, solver='liblinear', class_weight='balanced', max_iter=3000, tol=1e-3, warm_start= True,random_state=3)
        score = cv_performance(clf, X, y, k, metric)
        print("C: {:.6f} \t score: {:.4f}".format(C, score))
        scores.append((C, score))
    # Return the C value with the maximum score
    maxval = max(scores, key=lambda x: x[1])
    return maxval[0]

def run_challenge(X_challenge, y_challenge, X_heldout):
    # TODO:
    # Read challenge data
    # Train a linear classifier and apply to heldout dataset features
    # Use generate_challenge_labels to print the predicted labels
    print("================= Part 3 ===================")
    print("Part 3: Challenge")
    C_range = np.logspace(-4,2,13)
    best_C = select_C(X_challenge, y_challenge, C_range, 'l1', 5, metric= 'auroc')
    clf = LogisticRegression(penalty='l1', C=best_C, solver='liblinear', class_weight='balanced', max_iter=5000, random_state=3) ### TODO: define your classifier with appropriate hyperparameters
    clf.fit(X_challenge, y_challenge)
    y_score = clf.predict_proba(X_heldout)[:, 1]
    y_label = clf.predict(X_heldout)
    make_challenge_submission(y_label, y_score)

    y_pred = clf.predict(X_challenge)
    y_prob = clf.predict_proba(X_challenge)[:, 1]

    print("Training AUROC:", roc_auc_score(y_challenge, y_prob))
    print("Training F1-score:", f1_score(y_challenge, y_pred))
    print("Confusion Matrix:")
    print(confusion_matrix(y_challenge, y_pred))


if __name__ == '__main__':
    # Read challenge data
    X_challenge, y_challenge, X_heldout, feature_names = get_challenge_data()

    # TODO: Question 3: Apply a classifier to heldout features, and then use
    #       generate_challenge_labels to print the predicted labels
    run_challenge(X_challenge, y_challenge, X_heldout)
    test_challenge_output()
