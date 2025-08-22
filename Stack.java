package dsa_problems;

public class Stack<T extends Comparable<T>> {
	
	LinkedList<T> list = new LinkedList<T>();
	
	public void push(T data) {
		list.insertFirst(data);
	}

	public T pop() {
		return list.deleteFirst();
	}

	Node<T> minTop;

	public T getMin() {
		if (minTop == null)
			return null;
		return minTop.data;
	}

	public T peek() {
		return list.getFirst();
	}

	public boolean isEmpty() {
		return list.head == null;
	}

	public void printStack() {
		list.printList();
	}
}
