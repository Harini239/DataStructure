package linear_ds;

public class queue_java {

    // Node class for queue
    static class QueNode {
        int data;
        QueNode next;

        public QueNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Queue methods
    static class Queue {
        QueNode front = null; // First element
        QueNode rear = null;  // Last element
        int count = 0;

        // Enqueue - insert at rear
        public void enqueue(int data) {
            QueNode newNode = new QueNode(data);
            if (rear == null) { // Empty queue
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            count++;
            System.out.println("Enqueued: " + data);
        }

        // Dequeue - remove from front
        public int dequeue() {
            if (front == null) {
                System.out.println("Queue is empty");
                return -1;
            }
            int removedData = front.data;
            front = front.next;
            if (front == null) { // Queue became empty
                rear = null;
            }
            count--;
            return removedData;
        }

        // Display queue elements
        public void display() {
            if (front == null) {
                System.out.println("Queue is empty");
                return;
            }
            QueNode temp = front;
            System.out.print("Queue: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
            System.out.println("Length of the queue: " + count);
        }
    }

    // Main method
    public static void main(String[] args) {
        Queue q = new Queue();

        q.enqueue(40);
        q.enqueue(41);
        q.enqueue(42);
        q.enqueue(43);
        q.enqueue(44);
        q.enqueue(45);

        q.display();

        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());

        q.display();
    }
}
