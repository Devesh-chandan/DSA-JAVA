import java.util.*;

public class activitySelection {

    public static void main(String args[]) {
        int start[] = { 1, 3, 0, 5, 8, 5 };
        int end[] = { 2, 4, 6, 7, 9, 9 };

        // sorting using 2D array

        int activities[][] = new int[start.length][3];

        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];

        }
        // Lambda function ->Short form of big function
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        ArrayList<Integer> res = new ArrayList<>();
        int count = 1;
        res.add(activities[0][0]);
        int lastend = activities[0][2];

        for (int i = 0; i < end.length; i++) {
            if (activities[i][1] >= lastend) {
                count++;
                res.add(activities[i][0]);
                lastend = activities[i][2];
            }
        }

        System.out.println("Max activity are" + count);
        for (int i = 0; i < res.size(); i++) {
            System.out.println("A" + res.get(i) + " ");

        }

    }
}