import java.util.ArrayList;

public class maxelement {
    public static void main(String args[]) {
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(3);
        list.add(8);
        list.add(9);

        int maxel = Integer.MIN_VALUE;

        for (int i = 0; i < list.size(); i++) { // loop through all elements
            if (list.get(i) >= maxel) {
                maxel = list.get(i);
                // OR MAXEL=Math.max(maxel,list.get(i));
            }
        }

        System.out.println("Maximum element: " + maxel);
    }
}
