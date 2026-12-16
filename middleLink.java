
public class middleLink {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    static void display( Node head){
        while(head!=null){
            System.out.println(head.data);
            head=head.next;
        }
    }
    static void mid(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

        }
        System.out.println("the middle of node is: "+ slow.data);
    }
   public static void main(String[] args){
        Node a=new Node(10);
        Node b =new Node(20);
        Node c=new Node(30);
        Node d =new Node(40);
        Node e=new Node(50);
    
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        Node head;
        head=a;

        display(head);
        mid(head);
        
   }
    }

