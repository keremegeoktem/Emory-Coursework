/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment3;

public class HeapSort<T extends Comparable<T>> extends ComparisonSort<T> {
	// Use the Heap
	@Override
	public void sorted(T[] arr) {
		// TODO
		
		Heap<T> heap = new Heap<T>(true);

		for(int i = 0; i < arr.length; i++){
			heap.insert(arr[i]);
			nComparison++;
		}

		int length = heap.size();
		for(int j = 0; j < length; j++){
			arr[j] = heap.remove();
			nSwaps++;
		}

	}

}
