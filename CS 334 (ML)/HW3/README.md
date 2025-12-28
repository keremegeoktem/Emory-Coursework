# Homework Overview:
This project uses L1 and L2 regularization with Logistic Regression to determine the survival rates of real ICU patients. The dataset is not included in this submission.
The point of this homework was to first see the implementation of classroom concepts on a basic level, then use other optimization methods learned to make it more accurate.
Results are saved as a CSV file, which was later submitted to a leaderboard to see students' accuracies.
## Methods for feature extraction, HyperParameter&Model Selection, and a challenge for additional accuracy are below:
### hw3_main.py:
- generate_feature_vector(df)
- impute_missing_values(X)
- normalize_feature_matrix(X)
- get_train_test_split()
- fit(X,y)
- predict(X)
- decision_function(X)
- performance(clf trained, X test, y test, metric='accuracy')
- cv_performance(clf, X, y, metric='accuracy', k=5)
- plot_coefficients(X, y, penalty, C_range)
### hw3_challenge.py:
- generate_feature_vector_challenge(df)
- impute_missing_values_challenge(X)
- normalize_feature_matrix_challenge(X, feature_names)
- performance(clf, X, y_true, metric='accuracy')
- cv_performance(clf, X, y, k=5, metric='accuracy')
- run_challenge(X_challenge, y_challenge, X_heldout)

