/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment3;

public abstract class ComparisonSort<T extends Comparable<T>> implements Sort<T> {
	long nComparison;
	long nSwaps;
	long runtime;
	
	void init() {
		nComparison = 0;
		nSwaps = 0;
		runtime = 0;
	}
	
	protected long compare(T a, T b) {
		return a.compareTo(b);
	}
	
	protected void swap(T[] a, int i, T[] b, int j) {
		T tmp = a[i];
		a[i] = b[j];
		b[j] = tmp;
	}
	
	public T[] sort(T[] arr, boolean inplace) {
		long startTime = System.nanoTime();
		
		T[] newArr = null;
		if (inplace) {
			sorted(arr);
			newArr = arr;
		}
		else {
			newArr = arr.clone();
			sorted(newArr);
		}

		runtime = System.nanoTime() - startTime;
		
		return newArr;
	}

	public long getNComparisons() {
		return nComparison;
	}
	public long getNSwaps() {
		return nSwaps;
	}
	public long getRuntime() {
		return runtime;
	}
}