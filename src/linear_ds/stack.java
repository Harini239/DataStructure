package linear_ds;

public class stack {
    // Static inner class for stack node
    static class SNode {
        int data;
        SNode next;

        public SNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Top of stack
    static SNode top = null;

    // Push operation
    public static void push(int data) {
        SNode node = new SNode(data);
        node.next = top;
        top = node;
        System.out.println("Pushed: " + data);
    }

    // Pop operation
    public static int pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        int poppedData = top.data;
        top = top.next;
        return poppedData;
    }

    // Main method for testing
    public static void main(String[] args) {
        push(5);
        push(10);
        push(15);

        System.out.println("Popped: " + pop());
        System.out.println("Popped: " + pop());
        System.out.println("Popped: " + pop());
        System.out.println("Popped: " + pop()); // Empty stack case
    }
}
