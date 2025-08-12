package linear_ds;

public class Circular_Doubly_Linked_List {

    // Node class
    class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    private Node head = null;

    // Insert at beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            newNode.next = newNode.prev = newNode;
            head = newNode;
        } else {
            Node last = head.prev;

            newNode.next = head;
            newNode.prev = last;

            last.next = head.prev = newNode;
            head = newNode;
        }
    }

    // Insert at end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            newNode.next = newNode.prev = newNode;
            head = newNode;
        } else {
            Node last = head.prev;

            newNode.next = head;
            newNode.prev = last;

            last.next = head.prev = newNode;
        }
    }

    // Insert after a given node
    public void insertAfter(int targetData, int newData) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;
        do {
            if (current.data == targetData) {
                Node newNode = new Node(newData);

                newNode.next = current.next;
                newNode.prev = current;

                current.next.prev = newNode;
                current.next = newNode;

                return;
            }
            current = current.next;
        } while (current != head);

        System.out.println("Node with data " + targetData + " not found.");
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;
        System.out.print("List: ");
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Circular_Doubly_Linked_List cdll = new Circular_Doubly_Linked_List();

        cdll.insertAtEnd(10);
        cdll.insertAtEnd(20);
        cdll.insertAtBeginning(5);
        cdll.insertAfter(10, 15);

        cdll.display();
    }
}
