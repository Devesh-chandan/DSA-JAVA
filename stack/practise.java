import java.util.*;

public class practise {

    public static void main(String args[]) {
        int[] stocks = { 100, 80, 60, 70, 60, 85, 100 };

        Stack<Integer> s = new Stack<>();
        int[] span = new int[7];
        s.push(0);
        span[0] = 1;

        for (int i = 1; i < stocks.length; i++) {
            int currprice = stocks[i];

            while (!s.isEmpty() && stocks[s.peek()] < currprice) {
                s.pop();

            }
            if (s.isEmpty()) {
                span[i] = i + 1;
            } else {
                int prevhigh = s.peek();
                span[i] = i - prevhigh;

            }
            s.push(i);
        }

        for (int i = 0; i < span.length; i++) {
            System.out.print(span[i]);
        }

    }
}
