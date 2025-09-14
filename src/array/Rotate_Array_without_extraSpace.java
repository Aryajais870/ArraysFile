package array;

import java.util.Scanner;

public class Rotate_Array_without_extraSpace {
//    public static int[] Rotate(int[] arr , int k){
//        int n = arr.length;
//        k = k%n;
//        int p2 = (n-1)-(n-k)+1;
//        int j = n-1;
//        int temp = 0;
//        for(int i=n-k ; i<p2/2;i++ ){
//            temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            if(j>=0) j--;
//        }
//        j = n-k-1;
//        int p1 = (n-k-1)+1;
//        for(int i =0 ; i<p1/2 ; i++){
//            temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            if(j>=0)j--;
//        }
//        j = n-1;
//        for(int i=0;i<n/2;i++){
//            temp =arr[i];
//            arr[i] = arr[j];
//            arr[j]=temp;
//            if(j>=0)j--;
//        }
//        return arr;
//    }
    public static void Reverse(int[] arr , int st , int end){
        int n = arr.length;
        int temp = 0;
        int j = end;
        for(int i=st;i<j;i++){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            if(j>=0) j--;
        }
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
        System.out.println("Enter the no of rotation: ");
        int k = sc.nextInt();
         k = k%n;
        Reverse(arr ,0 ,n-k-1 );
        System.out.println("Array after rotation of part P1 :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        Reverse(arr,n-k,n-1);
        System.out.println("Array after rotation of part P2 :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        Reverse(arr,0,n-1);

        System.out.println("Array after rotation is :");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }

    }
}
