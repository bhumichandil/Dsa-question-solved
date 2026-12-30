package Array;

import java.util.Scanner;

public class Reverse {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        // int arr[] = {2,6,34,56,35,99,76};
        System.out.print("enter array size : ");
        int n = sc.nextInt();
        int arr[] = new int [n];
        System.out.print("enter  aaray: ");
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("its original array : ");
        for (int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int i =0;
        int j =n-1;
        
        while(i<j){
            int temp = arr[i];
             arr[i] = arr[j];
             arr[j] = temp;
             i++;
             j--;
        }
        System.out.print("reverse array: ");
        for(int ele : arr){
            System.out.print( ele +" ");
        }
        sc.close();

    }
}
