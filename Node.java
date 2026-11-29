

public class Node {
     int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
    public static void main(String[] args) {

        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d=new Node(5);
       Node head=a;
        d.next= head;
         head=d;

        a.next = b;
        b.next = c;

        while (head != null) {

            System.out.println(head.data);

            head = head.next;
        }
    }
}