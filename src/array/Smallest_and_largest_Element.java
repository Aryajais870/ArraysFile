package array;

import java.util.Arrays;

public class Smallest_and_largest_Element {
    public static void main(String[] args){
        int arr[] = {1,4,2,6,3,9,8};
        System.out.println("orignal array");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println();
        System.out.println("After Sorting array");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        int[] arr_2 = {arr[0],arr[arr.length-1]};
        System.out.println();
        System.out.println("Smallest and Largest Elements");
        for(int i=0;i<2;i++){
            System.out.print(arr_2[i]+" ");
        }
    }
}
