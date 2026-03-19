import java.util.*;
public class bubblesort {
    public static void sort(int arr[]){
        for(int turn=0;turn<arr.length-1;turn++){
            for(int j=0;j<arr.length-1-turn;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    
                    

                }
            }
        }
        System.out.print(arr);

    }
    

    public static void main(String args[]){
        int arr[]={1,3,4,5,2};
        sort(arr);
        

        



    }


}
