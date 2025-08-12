package linear_ds;

public class Stack_Pop_Push {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    
    private Node top = null;

   
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
        System.out.println("Pushed: " + value);
    }

 
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return -1;
        }

        int poppedValue = top.data;
        top = top.next;
        System.out.println("Popped: " + poppedValue);
        return poppedValue;
    }

 
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return top.data;
    }

   
    public boolean isEmpty() {
        return top == null;
    }

   
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        Node temp = top;
        System.out.print("Stack: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    
    public static void main(String[] args) {
        Stack_Pop_Push stack = new Stack_Pop_Push();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();       

        stack.pop();           
        stack.display();       

        System.out.println("Top element: " + stack.peek());
    }
}
