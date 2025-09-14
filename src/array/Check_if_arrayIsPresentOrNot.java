package array;

import java.util.Scanner;

public class Check_if_arrayIsPresentOrNot {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int[] freq = new int[1000005];
        for(int i=0 ; i<arr.length;i++){
            freq[arr[i]]++;
        }

        System.out.println(" Enter the no of query ");
        int q = sc.nextInt();
        while(q>0){
            System.out.println("Enter the number to be searched");
            int x = sc.nextInt();
            if(freq[x]>0){
                System.out.println("Yes Present");
            }
            else{
                System.out.println("Not Present");
            }
            q--;
        }
    }

}
