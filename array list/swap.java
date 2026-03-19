import java.util.*;
public class swap{
    public static void swap(ArrayList<Integer> list,int idx1,int idx2){
          
        int temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);

    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
          list.add(2);
        list.add(4);
        list.add(6);
        list.add(3);
        list.add(8);
        list.add(9);

        
        int idx1=1;
        int idx2=3;
        System.out.println(list);
        swap(list,1,3);
         System.out.println(list);


    }
}