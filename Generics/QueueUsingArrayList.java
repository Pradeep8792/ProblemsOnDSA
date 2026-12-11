package Generics;

import java.util.ArrayList;

public class QueueUsingArrayList {

    int size;
   
   ArrayList<Integer> value;
   QueueUsingArrayList(int size)
   {
        this.size=size;
       
        this.value = new ArrayList<>();
   }

   //enqueue
   public void enqueue(int value)
   {
       if(this.value.size()==this.size)
       {
            System.out.println("List is full");
            return ;
       }
       this.value.add(value);
   }
   //dequeue
   public int dequeue()
   {
        if(this.value.size()==0)
        {
            System.out.println("Queue is empty ");
            return -1;
        }
       return this.value.removeFirst();
   }
   
   //isEmpty
   public boolean isEmpty()
   {
        return this.value.isEmpty();
   }
   
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return ;
        }
        for(int i=0;i<value.size();i++)
        {
            System.out.println(this.value.get(i));
           
        }
     
    }

    public int peek()
    {
        return this.value.getFirst();
    }
}
