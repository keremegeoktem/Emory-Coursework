/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment3;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> implements PriorityQueue<T> {
	boolean isMinHeap = true;
	private ArrayList<T> heap; //If I do not add these two the constructor for Heap becomes irrelevant and I can not use heap outside of the Heap() method
	
	public Heap(boolean isMinHeap){
        // TODO: implement a constructor
		heap = new ArrayList<>();
		this.isMinHeap = isMinHeap;
    }
	
	// Print the heap (just for debugging)
	public void printHeap(){
		// TODO:
		System.out.println(heap);
	}

	public void heapify(int index, boolean upwards){
		if(upwards){
			while(index > 0){
				if(isMinHeap){
					if(heap.get(index).compareTo(heap.get((index-1)/2)) < 0){

						T temp = heap.get(index);
						heap.set(index, heap.get((index-1)/2));
						heap.set((index-1)/2,temp);
						
					}
					else{
						break;
					}
				}
				else{
					if(heap.get((index-1)/2).compareTo(heap.get(index)) < 0){

						T temp = heap.get(index);
						heap.set(index, heap.get((index-1)/2));
						heap.set((index-1)/2,temp);
					}
					else{
						break;
					}
				}

				index = (index-1)/2;
			}
		}
		else{
			while(2* index + 1 < heap.size()){
				int swappingIndex = 2*index+1;
				
				if(swappingIndex+1 < heap.size()){
					if(isMinHeap){
						if(heap.get(swappingIndex+1).compareTo(heap.get(swappingIndex)) < 0){
							swappingIndex++;
						}
					}
					else{
						if(heap.get(swappingIndex+1).compareTo(heap.get(swappingIndex)) > 0){
							swappingIndex++;
						}
					}
				}

				if(isMinHeap){
					if(heap.get(index).compareTo(heap.get(swappingIndex)) <= 0){
						break; //This means the heap order is correct
					}
				}
				else{
					if(heap.get(index).compareTo(heap.get(swappingIndex)) >= 0){
						break; //same as before, correct order
					}
				}

				T temp = heap.get(index);
				heap.set(index, heap.get(swappingIndex));
				heap.set(swappingIndex, temp); 
				
				index = swappingIndex;
			}
		}
	} //I added heapify helper method, Once again I do not know if we are only allowed to edit TODO sections but adding this makes it infinitely easier to understand

	@Override
	public void insert(T value) {
		// TODO Auto-generated method stub
		heap.add(value);
		heapify(heap.size()-1, true); 

	}

	@Override
	public T remove(){
		// TODO Auto-generated method stub
		if(heap.isEmpty()){
			return null;
		}
		T firstValue = heap.get(0);
		T lastValue = heap.remove(heap.size()-1);

		if(!heap.isEmpty()){
			heap.set(0, lastValue);
			heapify(0, false);
		}

		return firstValue;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		if(heap.size() != 0){
			return heap.size();
		}
		return 0;
	}
}