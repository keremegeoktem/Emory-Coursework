/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

package assignment2;

public interface Sort<T extends Comparable<T>> {
	void sorted(T[] arr);
	T[] sort(T[] arr, boolean inplace);
}
