/*
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

interface Queue<E> {
	void add (E ele);
	E remove();
	void printElements();
}

public class QueueList<E> implements Queue<E>{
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

	Node<E> first;
	Node<E> last;

	QueueList(){
		first = null;
		last = null;
	}

	public void add(E ele){
		Node<E> element = new Node<E>(ele, null);
		
		if(isEmpty()){
			first = element;
		}
		else{
			last.after = element;
		}
		last = element;
	}

	public E remove(){
		if(first == null){
			return null;
		}
		else{
			E x = first.getData();
			first = first.after;
			return x;
		}
	}

	public boolean isEmpty(){
		return first == null;
	}

	public void printElements(){
		if(isEmpty()){
			return;
		}
		else{
			Node<E> current = first;
			while(current != null){
				System.out.print(current.getData()+" ");
				current = current.after;
			}
		}
	}
}