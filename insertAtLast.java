class Node{
    int data;
    Node next;

    Node( int data){
        this.data=data;
        this.next=null;
    }
}
public class insertAtLast {
    public static void main(String[] args){


        Node a= new Node(10);
        Node b= new Node(20);
        Node c= new Node(30);
        Node d= new Node(40);
        Node newNode=new Node(50);

        Node head=a;

        a.next=b;
        b.next=c;
        c.next=d;
       
        
       Node temp =head;

        while(temp.next!=null){
            
             temp=temp.next;
                
        }
        temp.next=newNode;
        newNode.next=null;
            
        Node current= head;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
           

    }
}
