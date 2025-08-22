package dsa_problems;

public class QueueUsingStacksMain {
	public static void main(String[] args) {
		QueueUsingTwoStacks<Integer> Queue = new QueueUsingTwoStacks<Integer>();
		Queue.enqueue(10);
		Queue.enqueue(20);
		Queue.enqueue(30);
		Queue.enqueue(40);
		Queue.printQueue();
		System.out.println(Queue.dequeue());
		Queue.printQueue();
		System.out.println(Queue.peek());
	}
}
