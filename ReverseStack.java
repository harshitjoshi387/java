import java.util.Stack;

public class ReverseStack {

    static void insertAtBottom(Stack<Integer> s, int data) {

        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        int top = s.pop();

        insertAtBottom(s, data);

        s.push(top);
    }

    static void reverseStack(Stack<Integer> s) {

        if (s.isEmpty()) {
            return;
        }

        int top = s.pop();

        reverseStack(s);

        insertAtBottom(s, top);
    }

    public static void main(String[] args) {

        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Original: " + s);

        reverseStack(s);

        System.out.println("Reversed: " + s);
    }
}