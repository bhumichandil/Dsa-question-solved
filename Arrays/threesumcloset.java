package Arraysfile;
import java.util.Scanner;
public class threesumcloset {
    public static int sumclosest(int nums[], int target){
        int n = nums.length;
        int result = nums[0]+nums[1]+nums[2];
        for(int i=0;i<n-2;i++){
            for(int j=i+1;j<n-1;j++){
                for(int k=j+1;k<n;k++){
                    int sum = nums[i]+nums[j]+nums[k];


                    if(Math.abs(target-sum)<Math.abs(target-result)){
                        result = sum;
                    }
                    if(target==result){
                        return result;
                    }
                }
            }
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int nums[] = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println("enter target value");
        int target = sc.nextInt();
        System.out.println(sumclosest(nums,target));
        sc.close();
    }
    
}