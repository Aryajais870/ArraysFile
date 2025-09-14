package array;

public class CountStrictly_greater {
    public static void main(String[] args){
        int arr[] = {5,9,5,6,5};
        int x = 5;
        int count =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>x) count++;
        }
        System.out.println(count);
    }
}
