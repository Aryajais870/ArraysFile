package array;

import java.util.Scanner;

public class PairSum {
    public static int pairSum(int[] arr,int target){
        int n = arr.length;
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target)
                    count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        System.out.println("enter the target");
        int target = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int ans = pairSum(arr,target);
        System.out.println("total no of pairs:");
        System.out.println(ans);
    }
}
