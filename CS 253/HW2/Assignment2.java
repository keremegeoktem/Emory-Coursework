/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

package assignment2;

import java.util.Arrays;

// Assignment2.java
public class Assignment2 {
	public static void Q3A(ComparisonSort<Integer> sorting) {
		Integer[] arr = { 10, 4, 2, 6, 1 };
		System.out.println(sorting.getClass().getSimpleName());
		System.out.println("Before sorting:" + Arrays.toString(arr));
		sorting.sort(arr, true);
		System.out.println("# comparisons: " + sorting.getNComparisons());
		System.out.println("# swaps: " + sorting.getNSwaps());
		System.out.println("After sorting:" + Arrays.toString(arr));
	}
	
	public static void Q3B(int size) {
		Integer[] intArr = Utils.createRandomArray(Integer.class, size);
		Double[] doubleArr = Utils.createRandomArray(Double.class, size);
		
		assert intArr.length == size;
		for (Integer v: intArr) {
			assert v.getClass() == Integer.class;
		}
		
		assert doubleArr.length == size;
		for (Double v: doubleArr) {
			assert v.getClass() == Double.class;
		}
	}
	
	public static void Q3C(ComparisonSort<Integer> algo, int size) {
		Integer[] array = Utils.createRandomArray(Integer.class, size);
		
		algo.sort(array, true);
		System.out.println("Runtime: " + algo.runtime);
	}

	public static void main(String[] args) {
		Q3A(new BubbleSort<>());
		Q3A(new SelectionSort<>());
		Q3B(10);
		Q3C(new SelectionSort<>(), 100);
		Q3C(new SelectionSort<>(), 1000);
	}
}
