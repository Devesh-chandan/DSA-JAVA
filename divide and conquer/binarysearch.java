import java.util.*;

public  class binarysearch {
    public static int search(int arr[],int key){
        int si=0;
        int ei=arr.length-1;
        while(si<=ei){
            
            int mid=si+(ei-si)/2;
            if(arr[mid]==key){
                return mid;

            }
            if(arr[mid]>=key){
                ei=mid-1;
            }else{
                si=mid+1;
                
            }

     
        }
        return -1;


    }
    public static void main(String args[]){
        int arr[]={2,4,6,8,10,12,14};
        int key=10;

        System.out.println(search(arr,key));

        
        
    }
}
 
