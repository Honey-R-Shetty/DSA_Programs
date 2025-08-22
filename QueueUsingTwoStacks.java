package dsa_problems;

public class QueueUsingTwoStacks <T extends Comparable <T>>{
	Stack<T> s1 = new Stack<>();
	Stack<T> s2 = new Stack<>();
	
	public void enqueue(T data) {
		while(!s1.isEmpty()) {
			s2.push(s1.pop());
		}
		
		s1.push(data);
		
		while(!s2.isEmpty()) {
			s1.push(s2.pop());
		}
	}
	
	public T dequeue() {
		if(s1.isEmpty()) {
			System.out.println("Queue is empty");
		}
		return s1.pop();
	}
	
	public T peek() {
		if(s1.isEmpty()) {
			System.out.println("Queue is empty");
		}
		return s1.peek();
	}
	
	public void printQueue() {
		s1.printStack();
	}
}
