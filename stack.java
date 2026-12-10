public class stack {
    int[] arr;
    int top;

    stack(int size){
        arr=new int[size];
        top=-1;
    }

    public  void push(int data){
        if(top==arr.length-1){
            System.out.println("stack overflow");
            return;

        }
        top++;
        arr[top]=data;

    }
    public void pop(int data){
        if(top==-1){
            System.out.println("Stack empty");
            return;
        }
        System.out.println("removed: " +arr[top]);
        top--;
    }
    public void peek(){
        if(top==-1){
            System.out.println("Stack Empty");
            return;
        }
        System.out.println("peek: " + arr[top]);
    }
    public void display(){
        if(top==-1){
            System.out.println("Stack Empty");
            return;
        }
        for(int i=top;i>=0;i--){
            System.out.println(arr[i]);

        }
    }

    public static void main(String[] args){
        stack s1= new stack(5);
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.pop(40);
        s1.peek();
        s1.pop(30);
        s1.display();
    }
}
