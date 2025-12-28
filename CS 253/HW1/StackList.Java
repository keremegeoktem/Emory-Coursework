/*
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

interface Stack <E>{
	void push (E ele);
	E pop();
	int size();
}
class StackList <E> implements Stack <E>{
	public int length = 0;
	private class Node <E>{
		private Node<E> after;
		private E data;

		public void setData(E data){
			this.data = data;
		}

		public E getData(){
			return data;
		}

		public void setAfter(Node<E> after){
			this.after = after;
		}

		public Node(E data, Node<E> node){
			setData(data);
			setAfter(node);
		}
	}

	private Node <E> stack;
	StackList(){
		stack = null;
	}

	public void push (E ele){
		Node <E> element = new Node<E>(ele,stack);
		stack = element;
		length++;
	}

	public E pop(){
		if(stack == null){
			return null;
		}
		else{
			E x = stack.getData();
			stack = stack.after;
			length--;
			return x;
		}
	}

	public int size(){
		return length;
	}
}