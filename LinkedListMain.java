package dsa_problems;

public class LinkedListMain {
	public static void main(String[] args) {
		LinkedList<Integer> list1 = new LinkedList<>();
		list1.insert(1);
		list1.insert(3);
		list1.insert(5);
		list1.insert(7);
		list1.insert(9);

		LinkedList<Integer> list2 = new LinkedList<>();
		list2.insert(2);
		list2.insert(4);
		list2.insert(6);

		LinkedList<Integer> list3 = new LinkedList<>();
		list3.insert(5);
		list3.insert(1);
		list3.insert(2);
		list3.insert(7);
		list3.insert(3);
		list3.insert(6);
		
		list3.insertFirst(70);
		
		System.out.print("List 1: ");
		list1.printList();
		System.out.print("List 2: ");
		list2.printList();
		list3.sort();
		System.out.print("List 3: ");
		list3.printList();

		Node<Integer> l1 = new Node<Integer>(1);
		Node<Integer> l2 = new Node<Integer>(2);
		Node<Integer> l3 = new Node<Integer>(3);
		Node<Integer> l4 = new Node<Integer>(4);
		LinkedList<Integer> ch = new LinkedList<>();
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l1;

		System.out.println("Has Cycle ? : " + ch.isCyclic(l1));
		
		System.out.println("Is present : "+ list1.binarySearch(5));
		
		Node<Integer> mergedHead = LinkedList.merge(list1.head, list2.head);
		System.out.print("Merged List: ");
		Node<Integer> temp1 = mergedHead;
		while (temp1 != null) {
			System.out.print(temp1.data);
			if (temp1.next != null) {
				System.out.print(" → ");
			}
			temp1 = temp1.next;
		}
		System.out.println();
	}
	
}