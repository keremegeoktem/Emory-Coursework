/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment3;

import java.util.Arrays;

public class Assignment3 {
	public static void Q2(ComparisonSort<Integer> sorting) {
		Integer[] arr = { 10, 4, 2, 6, 1 };
		System.out.println(sorting.getClass().getSimpleName());
		System.out.println("Before sorting:" + Arrays.toString(arr));
		sorting.sort(arr, true);
		System.out.println("# comparisons: " + sorting.nComparison);
		System.out.println("# swaps: " + sorting.nSwaps);
		System.out.println("After sorting:" + Arrays.toString(arr));
	}
	
	public static void Q3A(ComparisonSort<Integer> algo, int size) {
		Integer[] array = Utils.createRandomArray(Integer.class, size);
		algo.sort(array, true);
		System.out.println("Runtime: " + algo.runtime);
	}

	public static void main(String[] args) {
		Q2(new HeapSort<>());
		Q3A(new HeapSort<>(), 100);
		Q3A(new HeapSort<>(), 10000);
	}
}
