class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

public class InsertAtBeginning {
   

    public static void main(String[] args){
        Node a = new Node(10);
        Node b= new Node(20);
        Node c=new Node(30);
        Node newNode=new Node(5);

        Node head=a;
        a.next=b;
        b.next=c;

        newNode.next=head;
        head=newNode;

        while(head!=null){
            System.out.println(head.data);
            head=head.next;
        }
    }
    
}
