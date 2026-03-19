import java.util.*;
public class sort { 
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
          list.add(2);
        list.add(4);
        list.add(6);
        list.add(3);
        list.add(8);
        list.add(9);
        System.out.print(list);
        Collections.sort(list);
        System.out.print(list);
 
}
}