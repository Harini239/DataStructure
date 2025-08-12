package linear_ds;

public class Doubly_Linked_List {
	
	    // Head of the list
	    Node head;

	    // Node class
	    class Node {
	        int data;
	        Node prev;
	        Node next;

	        Node(int data) {
	            this.data = data;
	            this.prev = null;
	            this.next = null;
	        }
	    }

	    // Add node at end (example method)
	    public void append(int data) {
	        Node newNode = new Node(data);

	        if (head == null) {
	            head = newNode;
	            return;
	        }

	        Node temp = head;
	        while (temp.next != null) {
	            temp = temp.next;
	        }

	        temp.next = newNode;
	        newNode.prev = temp;
	    }

	    // Display list forward
	    public void displayForward() {
	        Node temp = head;
	        System.out.print("Forward: ");
	        while (temp != null) {
	            System.out.print(temp.data + " ");
	            temp = temp.next;
	        }
	        System.out.println();
	    }

	    // Display list backward
	    public void displayBackward() {
	        Node temp = head;

	        // Move to the last node
	        while (temp != null && temp.next != null) {
	            temp = temp.next;
	        }

	        // Traverse backward
	        System.out.print("Backward: ");
	        while (temp != null) {
	            System.out.print(temp.data + " ");
	            temp = temp.prev;
	        }
	        System.out.println();
	    }

	    // Main method to test
	    public static void main(String[] args) {
	        Doubly_Linked_List dll = new Doubly_Linked_List();

	        dll.append(10);
	        dll.append(20);
	        dll.append(30);

	        dll.displayForward();   // Output: 10 20 30
	        dll.displayBackward();  // Output: 30 20 10
	    }
	}


	
		
		
	
		
		
	


	