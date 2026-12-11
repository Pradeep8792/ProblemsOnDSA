package Generics;
import  java.util.*;
public class MutualFriends {

    static ArrayList<String> getMutualFriends(ArrayList<String>  friendsList1 , ArrayList<String> friendsList2)
    {
        ArrayList<String> mutualFriends = new ArrayList<String>();
        for(int i=0;i<friendsList1.size();i++)
        {
            String name = friendsList1.get(i);
            for(int j=0;j<friendsList2.size();j++)
            {
                String name2 = friendsList2.get(j);
                if(name.equalsIgnoreCase(name2))
                {
                    mutualFriends.add(name);
                }
            }
        }
        return mutualFriends;
    }

    static ArrayList<String> getMutualFriendsV2(ArrayList<String>  friendsList1 , ArrayList<String> friendsList2)
    {
        ArrayList<String> mutualFriends = new ArrayList<String>();
        for(String name1 :friendsList1)
        { 
            for(String name2 : friendsList2)
            {
                if(name1.equalsIgnoreCase(name2))
                {
                    mutualFriends.add(name1);
                }
            }
        }
        return mutualFriends;
    }

    static ArrayList<String> getMutualFriendsFast(ArrayList<String>  friendsList1 , ArrayList<String> friendsList2)
    {
       
        ArrayList<String> mutualFriends = new ArrayList<String>();
        HashSet<String> list1Set = new HashSet<String>();
        for(String name1 :friendsList1)
        { 
            list1Set.add(name1.toLowerCase());
        }
        for(String name2 :friendsList2)
        {
            if(list1Set.contains(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }
        return mutualFriends;
    }

    static ArrayList<String> getMutualFriendsFastV2(ArrayList<String>  friendsList1 , ArrayList<String> friendsList2)
    { 
        ArrayList<String> mutualFriends = new ArrayList<String>();
        HashMap<String,Integer> list1Map= new HashMap<String,Integer>();
        for(String name1 :friendsList1)
        { 
            list1Map.put(name1.toLowerCase(),1);
        }
        for(String name2 :friendsList2)
        {
            if(list1Map.containsKey(name2.toLowerCase()))
            {
                mutualFriends.add(name2);
            }
        }
        return mutualFriends;
    }  

    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<String>();

        list1.add("Nagaraj");
        list1.add("Prajwal");
        list1.add("Girish");
        list1.add("Manohar");
        list1.add("Harish");
        System.out.println(list1);

        ArrayList<String> list2 = new ArrayList<String>();
        list2.add("Ramesh");
        list2.add("Babu");
        list2.add("Sharan");
        list2.add("Shambu");
        list2.add("Akash");
        list2.add("Nagaraj");
        list2.add("Girish");
        System.out.println(list2);

        ArrayList<String> mutualFriends = getMutualFriends(list1,list2);
        System.out.println(mutualFriends);
        System.out.println();
        System.out.println(getMutualFriendsV2(list1, list2));

        System.out.println();
        System.out.println(getMutualFriendsFast(list1, list2));

        System.out.println();
        System.out.println(getMutualFriendsFastV2(list1,list2));


    }
}
