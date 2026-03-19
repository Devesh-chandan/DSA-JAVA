import java.util.*;
public class modifiedbubblesort {
    public static void  modifysort(int arr[]){
        boolean swapped=false;

        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped =true;
                }
            }
            if(swapped==false){
                break;

            }
            
        }
        

    }
    public static void main(String args[]){
        int arr[]={2,4,3,1,5};
        


    }
}
