
import java.util.*;

public class areainhistogram {

    public static void maxArea(int arr[]) {
        int maxArea = 0;
        int nsr[] = new int[arr.length];
        int nsl[] = new int[arr.length];

        // Next smaller right

        Stack<Integer> s1 = new Stack<>();
        for (int i = arr.length-1; i >= 0; i--) {
            while (!s1.isEmpty() && arr[i] <= arr[s1.peek()]) {
                s1.pop();
            }
            if (s1.isEmpty()) {
                nsr[i] = arr.length;

            } else {
                nsr[i] = s1.peek();

            }
            s1.push(i);

        }

        // Next smaller left

        s1 = new Stack<>();
        for (int i = 0; i <= arr.length - 1; i++) {
            while (!s1.isEmpty() && arr[i] <= arr[s1.peek()]) {
                s1.pop();
            }
            if (s1.isEmpty()) {
                nsl[i] = -1;

            } else {
                nsl[i] = s1.peek();

            }
            s1.push(i);

        }

        // area :width=j-i-1==nsr[i]-nsl[i]-1
        // height=arr[i];

        for (int i = 0; i < arr.length; i++) {
            int ht = arr[i];
            int wd = nsr[i] - nsl[i] - 1;

            int area = ht * wd;
            maxArea = Math.max(area, maxArea);
        }

        System.out.println(maxArea);

    }

    public static void main(String args[]) {
        int arr[] = { 2, 1, 5, 6, 2, 3 };
        maxArea(arr);

    }
}
