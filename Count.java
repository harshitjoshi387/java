class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

public class Count{
    
    public static void main(String[] args){
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node head =a;
        a.next=b;
        b.next=c;
        c.next=d;
        int count=0;

        while(head!=null){
            
            count++;
            head=head.next;
        }
        System.out.println(count);
        
    }
}