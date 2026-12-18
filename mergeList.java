class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class mergeList {

    // Display Linked List
    public static void display(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    // Merge Two Sorted Linked Lists
    public static Node merge(Node head1, Node head2) {

        // If one list is empty
        if (head1 == null) return head2;
        if (head2 == null) return head1;

        Node head = null;
        Node tail = null;

        while (head1 != null && head2 != null) {

            Node selected;

            if (head1.data < head2.data) {
                selected = head1;
                head1 = head1.next;
            } 
            else {
                selected = head2;
                head2 = head2.next;
            }

            if (head == null) {
                head = selected;
                tail = selected;
            } 
            else {
                tail.next = selected;
                tail = selected;
            }
        }

        // Attach remaining nodes
        if (head1 != null) {
            tail.next = head1;
        }

        if (head2 != null) {
            tail.next = head2;
        }

        return head;
    }

    public static void main(String[] args) {

        // First Linked List
        Node a = new Node(10);
        Node b = new Node(30);
        Node c = new Node(50);
        Node d = new Node(70);

        a.next = b;
        b.next = c;
        c.next = d;

        // Second Linked List
        Node e = new Node(20);
        Node f = new Node(40);
        Node g = new Node(60);

        e.next = f;
        f.next = g;

        System.out.println("First List:");
        display(a);

        System.out.println("Second List:");
        display(e);

        Node result = merge(a, e);

        System.out.println("Merged List:");
        display(result);
    }
}