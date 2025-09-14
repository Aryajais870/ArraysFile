package array;

public class lastOccurrence {
    public static void main(String[] args){
        int[] arr = {5,6,5,3,5,4};
        int x =5;
        int lstIdx = -1;
        for(int i=0 ; i<arr.length;i++){
            if(arr[i]==x) lstIdx = i;
        }
        System.out.println(lstIdx);
    }
}
