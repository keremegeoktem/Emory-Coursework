/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

package assignment2;

public class SelectionSort<T extends Comparable<T>> extends ComparisonSort<T> {
	@Override
	public void sorted(T[] arr) {
        // TODO: implement bubble sort
        for(int i = 0; i < arr.length; i++){
			int min = i;
        	for(int j = i+1; j < arr.length; j++){
				nComparison++;
				if(arr[j].compareTo(arr[min]) < 0){
					min = j;
					nSwaps++;
				}
			}
			T temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
        }
	}
}
