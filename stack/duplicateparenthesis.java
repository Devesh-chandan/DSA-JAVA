import java.util.*;

//time complexity O(n)
public class duplicateparenthesis {

    public static boolean duplicate(String str) {

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // condition 2 closing
            if (ch == ')') {
                int count = 0;
                while (s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if (count < 1) {
                    return true;

                } else {
                    s.pop();

                }
            } else {
                // condition for opening
                s.push(ch);

            }

        }
        return false;
    }

    public static void main(String args[]) {
        String str = "(a+b)";
        System.out.println(duplicate(str));

    }
}
