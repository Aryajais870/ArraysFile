package array;

import java.util.Scanner;
// THIS CODE IS TO REVERSE A 2D ARRAYS
public class reversearray {
    public static void reverse(int[] arr){
        int temp=0;
        int i=0;
        int j=arr.length-1;
        while(i<j){
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no.of row :");
        int n = sc.nextInt();
        System.out.println("enter no.of column :");
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        System.out.println("enter the array :");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println();
        System.out.println("before reversing :");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

//        int mid  = m/2;
//        int temp=0;
//        bad way to reverse array:-
//        for(int i =0;i<n;i++){
//            for(int j=0;j<mid;j++){
//               temp = arr[i][j];
//               arr[i][j]=arr[i][m-1-j];
//               arr[i][m-1-j] = temp;
//            }
//        }

//       2nd and best way to reverse
        for(int i=0;i<n;i++){
            reverse(arr[i]);
        }

        System.out.println("after reversing");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }

    }
}
