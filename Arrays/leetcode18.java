package ArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class leetcode18{
    public static List<List<Integer>> foursum(int nums[],int target){
        List<List<Integer>>ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i =0;i<n-3;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;

            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;

                for(int k=j+1;k<n-1;k++){
                    if(k>j+1 && nums[k] == nums[k-1]) continue;

                    for(int l=k+1;l<n;l++){
                        if(l>k+1 && nums[l]==nums[l-1])continue;

                        long sum = (long) nums[i]+nums[j]+nums[k]+nums[l];
                        if(sum==target){
                            ArrayList<Integer>temp = new ArrayList<>();
                            temp.add(nums[i]);
                            temp.add(nums[j]);
                            temp.add(nums[k]);
                            temp.add(nums[l]);
                            ans.add(temp);
                        }
                    }
                }
            }
        }
        return ans;

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the Array size");
        int n = sc.nextInt();
        System.out.println("enter the array value");
        int nums[] = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println("enter the target value ");
        int target = sc.nextInt();

        System.out.println(foursum(nums,target));
        sc.close();
    }
}