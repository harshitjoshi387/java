class Node {

    int arr[];
    int front;
    int rear;
    int size;

    Node(int size) {
        arr = new int[size];
        front = 0;
        rear = -1;
        this.size = size;
    }

    // Insert
    void enqueue(int data) {
        if (rear == size - 1) {
            System.out.println("Queue is Full");
            return;
        }

        arr[++rear] = data;
    }

    // Delete
    void dequeue() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Removed: " + arr[front]);
        front++;
    }

    // Display
    void display() {
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class Queue {
    public static void main(String[] args) {

        Node q = new Node(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();
    }
}