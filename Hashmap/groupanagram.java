package HashMap;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;
import java.util.List;

public class groupanagram {
    public static List<List<String>> anagram(String[] str){
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<str.length;i++){
            String strs = str[i];
            char ch[] = strs.toCharArray();
            Arrays.sort(ch);
            String keys = new String(ch);
            if(!map.containsKey(keys)){
                map.put(keys, new ArrayList<>());
            }
            List<String> temp = map.get(keys);
            temp.add(strs);
        }

            List<List<String>> ans = new ArrayList<>();
            for(List<String> list : map.values()){
                ans.add(list);
            }
           return ans; 
        }
       
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of strings");
        int n = sc.nextInt();
        String str[] = new String[n];
        System.out.println("enter the strings");    
        for(int i=0;i<n;i++){
            str[i] = sc.next();
        }
        System.out.println("the group of anagrams are");
        List<List<String>> ans = anagram(str);
        System.out.println(ans);
        sc.close();
    }
}
