import java.util.*;

public class pairsum2pointer {
    public static boolean pairsum(ArrayList<Integer> nums,int target){
        int lp=0;
        int rp=nums.size()-1;
        while(nums.get(lp)<nums.get(rp)){
            if(lp+rp==target){
                return true;

            }
            else if(nums.get(lp)+nums.get(rp)<target){
                lp++;
            }
            else{
                rp--;
            }
            
            
            
        }
return false;

    }
    public static void main(String args[]){
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);
        nums.add(6);
        int target=12;
        System.out.print(pairsum(nums,12));


    }
}
