/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

package assignment2;

public class BubbleSort<T extends Comparable<T>> extends ComparisonSort<T> {
	@Override
	public void sorted(T[] arr) {
		// TODO: implement bubble sort
		for(int i = 0; i < arr.length; i++){
			for(int j = 0; j < arr.length-i-1; j++){
				if(arr[j+1].compareTo(arr[j]) < 0){
					T temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					nSwaps++;
				}
				nComparison++;

			}
		}
	}
}
