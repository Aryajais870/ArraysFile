package array;

import java.util.Scanner;

public class FirstRepeatingValue {
    public static int FirstRepeat(int[] arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j])
                    return arr[i];
            }
        }
       return -1;
    }
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the size: ");
         int n = sc.nextInt();
         int arr[] = new int[n];
         System.out.println("enter the array:");
         for(int i=0;i<arr.length;i++){
             arr[i] = sc.nextInt();
         }
         int ans = FirstRepeat(arr);
         System.out.println("first repeating value is:");
         System.out.println(ans);
     }
}
