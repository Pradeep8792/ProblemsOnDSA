package Generics;

import java.util.HashMap;

public class AnagramUsingArrayList {
    void main()
    {
        String str1 = "hellowelcome";
        String str2 = "bcihrefbiherf";

    }

   static  boolean isAnagram(String str1 , String str2)
    {
        boolean result =true;
        if(str1==null || str2 == null)
        {
            return false;

        }
        if(str1.length() != str2.length())
        {
            return false;
        }

        HashMap<Character,Integer> map =new HashMap<Character,Integer>();

        for(int i=0;i<str1.length();i++)
        {
            Character ch  = str1.charAt(i);
            if(map.containsKey(ch))
            {
                Integer currentCount =map.get(ch);
                currentCount++;
                map.put(ch, currentCount);
            }
            else
            {
                map.put(str1.charAt(i),1);
            }

        }
        for(Character ch : map.keySet())
        {
            System.out.println(ch+" = "+map.get(map));
        }
        return result;
    }

    public static void main(String[] args) {
        String str1 = "hellowelcome";
        String str2 = "bcihrefbiherf";

        System.out.println(isAnagram(str1,str2));
    }
}
