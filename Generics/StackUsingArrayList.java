package Generics;
import java.util.*;

public class StackUsingArrayList {

   
    ArrayList<Integer> value;

    int size =0;
    StackUsingArrayList(int size)
    {
        this.size=size;
        value= new ArrayList<>();
    }

    public void push(Integer data)
    {
        if(value.size() == size)
        {
            System.out.println("Stack is full");
            return ;
        }
        this.value.addLast(data);
    }
    
    Integer pop()
    {
        if(this.value.size() ==0)
        {
            System.out.println("list is empty");
            return -1;
        }
        return this.value.removeLast();
    }

    public Integer peek()
    {
        return this.value.getLast();
    }
    
    public boolean isEmpty()
    {
        return value.isEmpty();
    }


}
