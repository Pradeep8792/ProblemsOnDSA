package Generics;
import java.util.*;
public class ArrayListDemo
{
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("nagaraj");
        list.add("pradeep");
        list.add("Girish");

        for(int i=0;i<list.size();i++)
        {
            String name = list.get(i);
            System.out.println("Name :"+name +" :"+name.length());
        }
        
        list.addFirst("Manohar");
        list.addFirst("Prajwal");
        
        for(int i=0;i<list.size();i++)
        {
            String name = list.get(i);
            System.out.println("Name :"+name +" :"+name.length());
        }
        list.removeFirst();
        list.removeLast();

        System.out.println("Remove");
        for(int i=0;i<list.size();i++)
        {
            String name = list.get(i);
            System.out.println("Name :"+name +" :"+name.length());
        }

        if(list.contains("Girish"))
        {
            System.out.println("Present");
        }
    }

}