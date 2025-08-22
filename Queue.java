package dsa_problems;

class Queue<T extends Comparable<T>>{
	LinkedList<T> list = new LinkedList<T>();
	
	public int size() {
		return list.size;
	}
	public void enqueue(T data) {
	    list.insertLast(data); 
	}

	public T dequeue() {
	    return list.deleteFirst();
	}

	public T peek() {
	    return list.getFirst();
	}

	public boolean isEmpty() {
	    return list.size() == 0;
	}
	
	public void printQueue() {
		list.printList();
	}
}

