import java.util.*;

public class reversestack(s)
{

    public static void reverseStack(Stack<Integer> s) {
        int top = s.pop();
        reverseStack(s);

    }

    public static void main(String args[]) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        reverseStack(s);

    }

}
