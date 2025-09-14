package array;
//THIS CODE IS TO REVERSE A 1D ARRAY
public class reverseArrays {
    public static void main(String[] args){
            int[] arr = {1,2,3,4,5,6};
            int temp;
            int n=arr.length;
            for(int i=0;i<arr.length/2;i++){
                 temp=arr[i];
                 arr[i]=arr[n-1];
                 arr[n-1]=temp;
                 if(n>0)  n--;
            }
       for(int i=0;i<arr.length;i++){
           System.out.print(arr[i] +" ");

       }
    }
}
