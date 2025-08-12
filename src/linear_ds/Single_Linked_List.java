package linear_ds;

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Methods {
    static Node head = null;
    static int count = 0;

    public static void deleteAtEnd(int data) {
    	if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        count--;
    }

    public static void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        count++;
    }

    public static void insertAtPosition(int data, int pos) {
        if (pos < 1 || pos > count + 1) ;
        }
        	// Delete node at beginning
        	public static void deleteAtBeg() {
        	    if (head == null) {
        	        System.out.println("List is empty, nothing to delete.");
        	        return;
        	    }
        	    head = head.next;
        	    count--;
        	}

        	// Delete node at end
        	public static void deleteAtEnd() {
        	    if (head == null) {
        	        System.out.println("List is empty, nothing to delete.");
        	        return;
        	    }
        	    if (head.next == null) {
        	        head = null;
        	    } else {
        	        Node temp = head;
        	        while (temp.next.next != null) {
        	            temp = temp.next;
        	        }
        	        temp.next = null;
        	    }
        	    count--;
        	}

        	// Delete node at a given position
        	public static void deleteAtPosition(int pos) {
        	    if (head == null) {
        	        System.out.println("List is empty, nothing to delete.");
        	        return;
        	    }
        	    if (pos < 1 || pos > count) {
        	        System.out.println("Invalid position: " + pos);
        	        return;
        	    }
        	    if (pos == 1) {
        	        head = head.next;
        	    } else {
        	        Node temp = head;
        	        for (int i = 1; i < pos - 1; i++) {
        	            temp = temp.next;
        	        }
        	        temp.next = temp.next.next;
        	    }
        	    count--;
        	}


    public static void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
        System.out.println("The length of the list: " + count);
    }
}

public class Single_Linked_List extends Methods {
    public static void main(String[] args) {
    	deleteAtEnd(1);
    	deleteAtEnd(3);
    	deleteAtEnd(4);
    	deleteAtEnd(5);

        insertAtEnd(10);
        insertAtEnd(20);

        insertAtPosition(99, 3);  // Insert 99 at position 3

        display();  // Display list before deletion
       
        deleteAtBeg();
        System.out.println("After deleting at beginning:");
        display();

        deleteAtEnd();
        System.out.println("After deleting at end:");
        display();

        deleteAtPosition(3);
        System.out.println("After deleting at position 3:");
        display();
    }
}