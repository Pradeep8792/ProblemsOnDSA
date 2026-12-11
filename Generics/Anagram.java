
package Generics;
import java.util.*;

public class Anagram {

    public static boolean checkAnagram(String str1, String str2) {

        HashMap<Character, Integer> map = new HashMap<>();

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase(); 

        if (str1.length() != str2.length()) {
            return false;
        }

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        for (char letter1 : ch1) {
            map.put(letter1, map.getOrDefault(letter1, 0) + 1);
        }

        for (char letter2 : ch2) {

            if (!map.containsKey(letter2)) {
                return false;
            }

            map.put(letter2, map.get(letter2) - 1);
        }

        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }

        return true;
    }


    public static HashSet<Integer> twoSum(int arr[] , int target)
    {
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<arr.length-1;i++)
        { 
            if(arr[i]+arr[i+1]==target)
            {
                set.add(i);
                set.add(i+1);
            }

        }
        return set;
    }

    public static void main(String[] args) {

        String str1 = "aabbcc";
        String str2 = "bbccaa";

        System.out.println(checkAnagram(str1, str2));
        int arr[]={8,0,0,7,7,2};

        HashSet<Integer> set =new HashSet<>();
        System.out.println(twoSum(arr,9));
    }
}
