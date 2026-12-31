package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class targetexist {
     static ArrayList<Integer> multipleindices(int arr[],int target,int idx){
    // ArrayList<Integer> ans = new ArrayList<>();
        if(idx>=arr.length){
            return new ArrayList<Integer>();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        if(arr[idx] == target){
            ans.add(idx);
        }
        ArrayList<Integer>ans1 = multipleindices(arr, target, idx+1);
        ans.addAll(ans1);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // ArrayList<Integer> ans = new ArrayList<>();
        System.out.println("enter the array size = ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("enter the target value = ");
        int target = sc.nextInt();

        ArrayList<Integer> ans = multipleindices(arr,target,0);

        for(Integer i : ans){
            System.out.print(i+" ");
        }

        sc.close();
    }
}
