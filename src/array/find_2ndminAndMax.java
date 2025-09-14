package array;

import java.util.Scanner;
public class find_2ndminAndMax {
    public static int MaxandMin(int arr[]){
         int max = Integer.MIN_VALUE;
//         int min = Integer.MAX_VALUE;
         for(int i=0;i<arr.length;i++){
             if(arr[i]>max) max = arr[i];
//             if(arr[i]<min) min = arr[i];
         }
       return max;
    }
    public static int Snd_MaxAndMin(int arr[]){
        int mx = MaxandMin(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==mx){
                arr[i] = Integer.MIN_VALUE;
            }
        }
        mx = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mx) mx = arr[i];
        }
        return mx;

    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array:");
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int ans = Snd_MaxAndMin(arr);
        System.out.println("2nd max is:");
        System.out.println(ans);
    }
}
