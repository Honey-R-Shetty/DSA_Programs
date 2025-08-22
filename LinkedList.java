package dsa_problems;

public class LinkedList<T extends Comparable<T>> {
	Node<T> head;
	int size;
	
	public int size() {
		return size;
	}
	
	public void insert(T data) {
		Node<T> next = new Node<>(data);
		if (head == null) {
			head = next;
			size++;
			return;
		}
		Node<T> temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = next;
		size++;
	}
	
	public void insertFirst(T data) {
		Node<T> node = new Node<>(data);
		if (head == null) {
			head = node;
			size++;
			return;
		}
		node.next = head;
		head=node;
		size++;
	}
	
	public void insertLast(T data) {
		Node<T> node = new Node<>(data);
		if (head == null) {
			head = node;
			size++;
			return;
		}
		Node<T> temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next=node;
		size++;
	}
	
	public T deleteFirst() {
		if(head == null) {
			System.out.println("List is empty");
			return null;
		}
		T data = head.data;
		head = head.next;
		size--;
		return data;
	}
	
	public T deleteLast() {
		if(head == null) {
			System.out.println("List is empty");
			return null;
		}
		Node<T> temp = head;
		Node<T> prev = null;
		while(temp.next != null) {
			prev = temp;
			temp = temp.next;
		}
		prev.next=null;
		size--;
		return temp.data;
	}
	
	public void printList() {
		Node<T> temp = head;
		if (temp == null) {
			System.out.println("List is empty");
			return;
		}
		while (temp.next != null) {
			System.out.print(temp.data + " → ");
			temp = temp.next;
		}
		System.out.println(temp.data);
	}

	public void reverse() {
		Node<T> prev = null;
		Node<T> current = head;
		while (current != null) {
			Node<T> next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
	}

	public boolean isCyclic(Node<T> head) {
		if (head == null || head.next == null)
			return false;
		Node<T> fast = head;
		Node<T> slow = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow == fast)
				return true;
		}
		return false;
	}
	
	public T getFirst() {
		return head.data;
	}
	
	public T getLast() {
		if(head == null)
			return null;
		Node<T> temp = head;
		while(temp.next!= null) {
			temp = temp.next;
		}
		return temp.data;
	}
	public int search(T key) {
		Node<T> temp = head;
		int index = 0;
		if (temp == null) {
			System.out.println("List is empty..");
			return -1;
		}
		while (temp != null) {
			if (temp.data.equals(key)) {
				return index;
			}
			index++;
			temp = temp.next;
		}
		return -1;
	}

	public static <T extends Comparable<T>> Node<T> merge(Node<T> head1, Node<T> head2) {
		if (head1 == null || head2 == null)
			return (head1 == null) ? head2 : head1;

		if (head1.data.compareTo(head2.data) <= 0) {
			head1.next = merge(head1.next, head2);
			return head1;
		} else {
			head2.next = merge(head1, head2.next);
			return head2;
		}
	}

	private Node<T> getMiddle(Node<T> head) {
	    if (head == null) 
	    	return head;
	    
	    Node<T> slow = head, fast = head;

	    while (fast.next != null && fast.next.next!= null) {
	        slow = slow.next;
	        fast = fast.next.next;
	    }
	    return slow;
	}
	
	private Node<T> getMiddle(Node<T> start, Node<T> end) {
	    if (head == null) 
	    	return head;
	    
	    Node<T> slow = start, fast = start;

	    while (fast.next != end && fast.next.next != end) {
	        slow = slow.next;
	        fast = fast.next.next;
	    }
	    return slow;
	}

	public Node<T> mergeSort(Node<T> head) {
		if (head == null || head.next == null)
			return head;

		Node<T> middleElement = getMiddle(head);
		Node<T> nextOfMiddle = middleElement.next;
		middleElement.next = null;

		Node<T> left = mergeSort(head);
		Node<T> right = mergeSort(nextOfMiddle);

		return merge(left, right);
	}

	public Node<T> sort() {
		return head = mergeSort(head);
	}

	public boolean binarySearch(T key) {
		Node<T> start = head;
		Node<T> end = null;

		while (start != end) {
			Node<T> mid = getMiddle(start, end);
			if (mid == null)
				return false;
			if (mid.data.compareTo(key) == 0) {
				return true;
			} else if (mid.data.compareTo(key) < 0) {
				start = mid.next;
			} else
				end = mid;
		}
		return false;
	}
}
