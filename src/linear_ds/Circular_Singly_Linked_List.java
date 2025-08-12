package linear_ds;

public class Circular_Singly_Linked_List {
    Node last = null;

    
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

   
    void insertEnd(int data) {
        Node newNode = new Node(data);
        if (last == null) {
            last = newNode;
            last.next = last;
        } else {
            newNode.next = last.next;
            last.next = newNode;
            last = newNode;
        }
    }

   
    void display() {
        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = last.next;
        System.out.print("List: ");
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != last.next);
        System.out.println();
    }

    
    void deleteBegin() {
        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node first = last.next;
        if (last == first) {
            last = null;
        } else {
            last.next = first.next;
        }

        System.out.println("Deleted from beginning: " + first.data);
    }

   
    void deleteEnd() {
        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = last.next;
        if (last == current) {
            System.out.println("Deleted from end: " + last.data);
            last = null;
            return;
        }

        while (current.next != last) {
            current = current.next;
        }

        System.out.println("Deleted from end: " + last.data);
        current.next = last.next;
        last = current;
    }

    
    void deleteValue(int key) {
        if (last == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = last.next;
        Node prev = last;
        boolean found = false;

        do {
            if (current.data == key) {
                found = true;
                break;
            }
            prev = current;
            current = current.next;
        } while (current != last.next);

        if (!found) {
            System.out.println("Value " + key + " not found.");
            return;
        }

        if (current == last && current == last.next) {
            last = null;
        } else if (current == last) {
            prev.next = current.next;
            last = prev;
        } else if (current == last.next) {
            last.next = current.next;
        } else {
            prev.next = current.next;
        }

        System.out.println("Deleted value: " + key);
    }

    
    public static void main(String[] args) {
        Circular_Singly_Linked_List cll = new Circular_Singly_Linked_List();

        
        cll.insertEnd(10);
        cll.insertEnd(20);
        cll.insertEnd(30);
        cll.insertEnd(40);
        cll.display(); 

        
        cll.deleteBegin(); 
        cll.display();     

       
        cll.deleteEnd();   
        cll.display();     

        
        cll.deleteValue(20); 
        cll.display();       

        
        cll.deleteValue(100); 
    }
}
