package dsa_problems;

public class QueueMain{
	public static void main(String[] args) {
		Queue<Integer> queue = new Queue<>();
		
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.print("Queue after enqueue: ");
        queue.printQueue();
        System.out.println("Size: " + queue.size());

        System.out.println("Front element (peek): " + queue.peek());
        
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.print("Queue after dequeue: ");
        queue.printQueue();
        System.out.println("Size: " + queue.size());

        System.out.println("Is queue empty " + queue.isEmpty());
	}
}