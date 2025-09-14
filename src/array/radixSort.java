package array;

public class radixSort {
    static int findMax(int[] arr){
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    static void countSort(int[] arr,int place){
        int n = arr.length;
        int[] count = new int[10];
        int[] output = new int[n];
        for(int i=0;i<arr.length;i++){
            count[(arr[i]/place)%10]++;  //COUNT OF DIGIT IS STORED
        }
        for(int i=1;i<count.length;i++){
            count[i] += count[i-1]; // PREFIX SUM
        }
       for(int i=n-1 ; i>=0 ; i--){
           int idx = count[(arr[i]/place)%10] - 1;
           output[idx] = arr[i];
           count[(arr[i]/place)%10]--;
       }
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }

    }
    static void radixSort(int[] arr){
        int max = findMax(arr); //maxElement mi jayega
        //apply count sort to sort element on basis of place value
        for(int place = 1 ; max / place > 0 ; place *= 10){
             countSort(arr,place);
        }
    }
    public static void main(String[] args){
       int[] arr = {43,453,626,894,0,3};
       radixSort(arr);
       for(int val : arr){
           System.out.print(val + " ");
       }
        System.out.println();
    }
}
