package array;

import java.util.Scanner;

public class storeIdx {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("enter the no to search");
        int x = sc.nextInt();
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x) count++;
        }
        int j=0;
        int idx[] = new int[count];
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
               idx[j] = i;
               j++;
            }
        }
        System.out.println("the idx array is:");
        for(int i=0 ;i<idx.length;i++){
            System.out.println(idx[i]+"");
        }
    }
}
