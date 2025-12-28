/*
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

interface Queue<E> {
	void add (E ele);
	E remove();
	void printElements();
}

public class QueueArray<E> implements Queue<E>{
	int first;
	int last;
	Object[] queue;
	
	QueueArray(int capacity){
		first = 0;
		last = 0;
		queue = new Object[capacity+1];
	}

	public void add(E ele){
		int next = (last+1) % queue.length;
		if(next == first){
			return;
		}
		else{
			queue[last] = ele;
			last = next;
		}
	}
	public E remove(){
		if (first == last){
			return null;
		}
		else{
			E x = (E)queue[first];
			first = (first+1) % queue.length;
			return x;
		}
	}
	public void printElements(){
		if(first == last){
			return;
		}
		else{
			int i = first;
			while (i != last){
				System.out.println(queue[i]+" ");
				i = (i+1) % queue.length;
			}
		}
	}
}