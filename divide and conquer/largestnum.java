public class largestnum {
    public static int largest(int arr[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];

            }
        }
        return largest;
        
    }
    public static void main(String args[]){
        int arr[]={1,2,6,3,8};
        System.out.println(largest(arr));

    }
}
