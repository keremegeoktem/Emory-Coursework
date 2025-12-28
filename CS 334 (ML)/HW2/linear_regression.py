"""
Linear Regression
~~~~~~
Follow the instructions in the homework to complete the assignment.
"""

import numpy as np
import matplotlib.pyplot as plt
from helper import load_data
import time

def generate_polynomial_features(X, M):
    """
    Create a polynomial feature mapping from input examples. Each element x
    in X is mapped to an (M+1)-dimensional polynomial feature vector 
    i.e. [1, x, x^2, ...,x^M].

    Args:
        X: np.array, shape (N, 1). Each row is one instance.
        M: a non-negative integer
    
    Returns:
        Phi: np.array, shape (N, M+1)
    """
    # TODO: Implement this function
    exponents = np.arange(M+1)
    Phi = X ** exponents
    return Phi

def calculate_squared_loss(X, y, theta):
    """
    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        theta: np.array, shape (d,)
    
    Returns:
        loss: float. The empirical risk based on squared loss as defined in the assignment.
    """
    # TODO: Implement this function
    N = X.shape[0]
    error = y - (X @ theta)
    loss = 0.5 * np.sum(error ** 2)/ N
    return loss

def calculate_RMS_Error(X, y, theta):
    """
    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        theta: np.array, shape (d,)

    Returns:
        E_rms: float. The root mean square error as defined in the assignment.
    """
    # TODO: Implement this function
    N = X.shape[0]
    E_rms = np.sqrt(np.sum((y - (X @ theta))**2) / N)
    return E_rms


def ls_gradient_descent(X, y, learning_rate=0):
    """
    Implements the Gradient Descent (GD) algorithm for least squares regression.
    Note:
        - Please use the stopping criteria: number of iterations >= 1e6 or |new_loss - prev_loss| <= 1e-10
    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        learning_rate: float, the learning rate for GD
    
    Returns:
        theta: np.array, shape (d,)
    """
    # TODO: Implement this function
    N,d = X.shape
    theta = np.zeros(d,dtype=float)

    prev_loss = None
    iterations = 0

    while iterations < 1e6:
        gradient = (X.T @ (X @ theta - y)) / N
        theta -= learning_rate * gradient
        new_loss = 0.5 * np.sum((y - (X @ theta)) ** 2)/ N
        if prev_loss is not None:
            if abs(new_loss - prev_loss) <= 1e-10:
                break
        prev_loss = new_loss
        iterations += 1
    return theta


def ls_stochastic_gradient_descent(X, y, learning_rate=0):
    """
    Implements the Stochastic Gradient Descent (SGD) algorithm for least squares regression.
    Note:
        - Please do not shuffle your data points.
        - Please use the stopping criteria: number of iterations >= 1e6 or |new_loss - prev_loss| <= 1e-10
    
    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        learning_rate: float or 'adaptive', the learning rate for SGD
    
    Returns:
        theta: np.array, shape (d,)
    """
    # TODO: Implement this function
    N,d = X.shape
    theta = np.zeros(d, dtype=float)
    prev_loss = None
    iterations = 0
    updates = 0
    base_rate = 0.05
    while iterations < 1e6:
        for i in range(N):
            x_i = X[i]
            y_i = y[i]
            gradient = ((x_i @ theta) - y_i) * x_i
            if learning_rate == 'adaptive':
                rate = base_rate/np.sqrt(updates + 1)
            else:
                rate = learning_rate
            theta -= rate * gradient
            updates +=1
        new_loss = 0.5*np.sum((y - (X @ theta))**2) / N
        if prev_loss is not None:
            if abs(new_loss - prev_loss) <= 1e-10:
                break
        prev_loss = new_loss
        iterations += 1
    return theta


def ls_closed_form_solution(X, y, reg_param=0):
    """
    Implements the closed form solution for least squares regression.

    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        reg_param: float, an optional regularization parameter

    Returns:
        theta: np.array, shape (d,)
    """
    #I left this function as the second version, we change it in 3.2 from what it was at 3.1
    #The instructions were not clear which version to leave here, so I am going to assume this is correct
    # TODO: Implement this function
    d = X.shape[1]
    I = np.eye(d)

    try:
        theta = np.linalg.solve(X.T @ X + reg_param * I,X.T @ y)
    except np.linalg.LinAlgError:
        theta = np.linalg.pinv(X.T @ X + reg_param * I) @ X.T @ y
    return theta


''' Uncomment this if you are attempting the extra credit
def weighted_ls_closed_form_solution(X, y, weights, reg_param=0):
    """
    Implements the closed form solution for weighted least squares regression.

    Args:
        X: np.array, shape (N, d) 
        y: np.array, shape (N,)
        weights: np.array, shape (N,), the weights for each data point
        reg_param: float, an optional regularization parameter

    Returns:
        theta: np.array, shape (d,)
    """
    # TODO: Implement this function
    theta = ???
    return theta
'''


def part_1(fname_train):
    """
    This function should contain all the code you implement to complete part 1
    """
    print("========== Part 1 ==========")

    X_train, y_train = load_data(fname_train)
    Phi_train = generate_polynomial_features(X_train, 1)

    # Example of how to use the functions
    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate=0.01)
    print('Time elapsed:', time.process_time() - start)

    # TODO: Add more code here to complete part 1
    ##############################
    """
    When I first did this I made the functions return #iterations for the table in 3.1
    I had to remove this completely and commented out the update functions for SGDs since returning iterations broke the autograder."""

    start = time.process_time()
    theta = ls_gradient_descent(Phi_train, y_train, learning_rate=1e-4)
    print(' GD 10^-4:', theta[0], theta[1], 'Time elapsed: ',time.process_time()- start)
    start = time.process_time()
    theta = ls_gradient_descent(Phi_train, y_train, learning_rate=1e-3)
    print('GD 10^-3:',theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_gradient_descent(Phi_train, y_train, learning_rate=1e-2)
    print('Gd 10^-2:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_gradient_descent(Phi_train, y_train, learning_rate=1e-1)
    print('GD 10^-1:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate=1e-4)
    """iterations *= Phi_train.shape[0]"""
    print('SGD 10^-4:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate=1e-3)
    """iterations *= Phi_train.shape[0]"""
    print('SGD 10^-3:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate=1e-2)
    """iterations *= Phi_train.shape[0]"""
    print('SgD 10^-2:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate=1e-1)
    """iterations *= Phi_train.shape[0]"""
    print('SGD 10^-1:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_closed_form_solution(Phi_train, y_train, 0)
    print('Closed form:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    start = time.process_time()
    theta = ls_stochastic_gradient_descent(Phi_train, y_train, learning_rate='adaptive')
    """iterations *= Phi_train.shape[0]"""
    print('ADAPTIVE SGD:', theta[0], theta[1],'Time elapsed: ',time.process_time()- start)

    print("Done!")


def part_2(fname_train, fname_validation):
    """
    This function should contain all the code you implement to complete part 2
    """
    print("=========== Part 2 ==========")

    X_train, y_train = load_data(fname_train)
    X_validation, y_validation = load_data(fname_validation)

    # TODO: Add more code here to complete part 2
    ##############################

    M = 10
    Phi_train = generate_polynomial_features(X_train, M)
    Phi_validation = generate_polynomial_features(X_validation, M)

    train_rms = []
    validation_rms = []
    lambdas_plot = []

    lam = 0.0
    theta = ls_closed_form_solution(Phi_train,y_train,reg_param=lam)
    train_rms.append(calculate_RMS_Error(Phi_train,y_train,theta))
    validation_rms.append(calculate_RMS_Error(Phi_validation,y_validation,theta))
    lambdas_plot.append(lam)
    p = -8
    while p != 1:
        lam = 10.0**p
        theta = ls_closed_form_solution(Phi_train, y_train, reg_param=lam)
        train_rms.append(calculate_RMS_Error(Phi_train,y_train,theta))
        validation_rms.append(calculate_RMS_Error(Phi_validation,y_validation,theta))
        lambdas_plot.append(lam)
        p+=1

    plt.figure()
    plt.scatter(lambdas_plot,train_rms,label='Train',marker='o',color='red')
    plt.plot(lambdas_plot,train_rms,color='red')
    plt.scatter(lambdas_plot,validation_rms,label='Validation',marker='o',color='blue')
    plt.plot(lambdas_plot,validation_rms,color='blue')
    plt.xlabel('Lambda')
    plt.ylabel('Erms')
    plt.xscale('symlog', linthresh=1e-9)
    plt.xticks(
        lambdas_plot,
        ['0','10^-8','10^-7','10^-6','10^-5','10^-4','10^-3','10^-2','10^-1','10^0']
    )
    plt.yticks([0.1,0.2,0.3])
    plt.legend()
    plt.grid(False)
    plt.show()

          

    print("Done!")


''' Uncomment this if you are attempting the extra credit
def extra_credit(fname_train, fname_validation):
    """
    This function should contain all the code you implement to complete extra credit
    """
    print("=========== Extra Credit ==========")

    X_train, y_train, weights_train = load_data(fname_train, weighted=True)
    X_validation, y_validation, weights_validation = load_data(fname_validation, weighted=True)

    # TODO: Add more code here to complete the extra credit
    ##############################

    print("Done!")
'''


def main(fname_train, fname_validation):
    part_1(fname_train)
    part_2(fname_train, fname_validation)
#    extra_credit(fname_train, fname_validation)


if __name__ == '__main__':
    main("data/linreg_train.csv", "data/linreg_validation.csv")
