import java.util.*;

public class maxwater2pointer {
    public static int store(ArrayList<Integer> height){
        int maxwater=0;
        
        int lp=0;
        int rp=height.size()-1;

        
        while(lp<rp){
            int ht=Math.min(height.get(lp),height.get(rp));
        int width=rp-lp;
        int currwater=width*ht;
        maxwater=Math.max(maxwater,currwater);
        if(height.get(lp)<height.get(rp)){
            lp++;
        }else{
            rp--;
        }
 
        }
        return maxwater;

    }
    public static void main(String args[]){
        ArrayList<Integer> height=new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(3);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.print(store(height));


    }
}
