//leetcode 242
package HashMap;

import java.util.HashMap;
import java.util.Scanner;

public class validanagram {
    public static boolean anagram(String str1,String str2){
        if(str1.length()!=str2.length()){
            return false;
        }
        HashMap<Character,Integer> map1 = new HashMap<>();
        for(int i=0;i<str1.length();i++){
            Character ch = str1.charAt(i);
            if(!map1.containsKey(ch)){
                map1.put(ch,1);
            }
            else{
                int charfrequency = map1.get(ch);
                map1.put(ch,charfrequency+1);
            }
        }
        HashMap<Character,Integer> map2 = new HashMap<>();
        for(int i=0;i<str2.length();i++){
            Character ch2 = str2.charAt(i);
            if(!map2.containsKey(ch2)){
                map2.put(ch2,1);
            }
            else{
                int currfreq = map2.get(ch2);
                map2.put(ch2,currfreq+1);
            }
        }
        return map1.equals(map2);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
            System.out.println("enter the first string");
            String str1 = sc.nextLine();
            System.out.println("enter the second string");
            String str2 = sc.nextLine();
        System.out.println(anagram(str1, str2));
           

      sc.close();  
    }
}
