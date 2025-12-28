/*
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
interface Stack <E>{
	void push (E ele);
	E pop();
	int size();
}
class StackArray<E> implements Stack <E>{
	Object[] stack;
	int topIndex;

	StackArray(int capacity){
		stack = new Object[capacity];
		topIndex = 0; 
	}

	public void push(E ele){
		if(topIndex >= stack.length){
			return;
		}
		stack[topIndex] = ele;
		topIndex++;
	}
	public E pop(){
		if(topIndex == 0){
			return null;
		}
		else{
			topIndex--;
			return (E)stack[topIndex];
		}
	}
	public int size(){
		return topIndex+1;
	}
}