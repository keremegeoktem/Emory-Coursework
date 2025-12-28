"""
Vectorization Comparison for Computing Sum of Squares
~~~~~~
Follow the instructions in the homework to complete the assignment.
"""
import pandas as pd
import numpy as np
import timeit as ti
import matplotlib.pyplot as mp

def gen_random_samples(n):
    """
    Generate n random samples using the
    numpy random.randn module.

    Returns
    ----------
    sample : 1d array of size n
        An array of n random samples
    """
    # TODO: Implement this function
    return np.random.randn(n)


def sum_squares_for(samples):
    """
    Compute the sum of squares using a forloop

    Parameters
    ----------
    samples : 1d-array with shape n
        An array of numbers.

    Returns
    -------
    ss : float
        The sum of squares of the samples
    """
    # TODO: Implement this function
    ss = 0.0
    for x in samples:
        ss += x*x
    return ss


def sum_squares_np(samples):
    """
    Compute the sum of squares using Numpy's dot module

    Parameters
    ----------
    samples : 1d-array with shape n
        An array of numbers.

    Returns
    -------
    ss : float
        The sum of squares of the samples
    """
    # TODO: Implement this function
    return float(np.dot(samples,samples))


def time_ss(sample_list):
    """
    Time it takes to compute the sum of squares
    for varying number of samples. The function should
    generate a random sample of length s (where s is an 
    element in sample_list), and then time the same random 
    sample using the for and numpy loops.

    Parameters
    ----------
    samples : list of length n
        A list of integers to .

    Returns
    -------
    ss_dict : Python dictionary with 3 keys: n, ssfor, ssnp.
        The value for each key should be a list, where the 
        ordering of the list follows the sample_list order 
        and the timing in seconds associated with that 
        number of samples.
    """
    # TODO: Implement this function
    n = list(sample_list)
    ssfor= []
    ssnp = []

    for s in n:
        samples = gen_random_samples(int(s))
        
        start = ti.default_timer()
        _ = sum_squares_for(samples)
        ssfor.append(ti.default_timer() - start)

        start = ti.default_timer()
        _ = sum_squares_np(samples)
        ssnp.append(ti.default_timer() - start)

    return {'n': n, 'ssfor': ssfor, 'ssnp' : ssnp}


def timess_to_df(ss_dict):
    """
    Time the time it takes to compute the sum of squares
    for varying number of samples.

    Parameters
    ----------
    ss_dict : Python dictionary with 3 keys: n, ssfor, ssnp.
        The value for each key should be a list, where the 
        ordering of the list follows the sample_list order 
        and the timing in seconds associated with that 
        number of samples.

    Returns
    -------
    time_df : Pandas dataframe that has n rows and 3 columns.
        The column names must be n, ssfor, ssnp and follow that order.
        ssfor and ssnp should contain the time in seconds.
    """
    # TODO: Implement this function
    return pd.DataFrame({'n': ss_dict['n'], 'ssfor': ss_dict['ssfor'], 'ssnp': ss_dict['ssnp']},columns=['n','ssfor','ssnp'])

def plot_speed():
    n_list = [10,100,1000,10000,100000,1000000,10000000]

    timings = time_ss(n_list)

    df = timess_to_df(timings)

    mp.figure(figsize=(8,5))

    mp.scatter(df['n'], df['ssfor'], marker='o', color='tab:blue', label='for-loop')
    mp.scatter(df['n'], df['ssnp'],  marker='^', color='tab:orange', label='np')

    mp.xlabel('n (number of samples)')
    mp.ylabel('time (seconds)')
    mp.title('Sum of Squares: for-loop vs NumPy')
    mp.legend()
    mp.grid(True, which='both', linestyle='--', alpha=0.4)

    mp.tight_layout()
    mp.show()

def main():
    # generate 100 samples
    samples = gen_random_samples(100)
    # call the for version
    ss_for = sum_squares_for(samples)
    # call the numpy version
    ss_np = sum_squares_np(samples)
    # make sure they are approximately the same value
    import numpy.testing as npt
    npt.assert_almost_equal(ss_for, ss_np, decimal=5)
    d = time_ss([1, 50, 100, 1000])
    df = timess_to_df(d)
    print(df.head())
    plot_speed()


if __name__ == "__main__":
    main()
