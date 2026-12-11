package DoubleEndedQueue;

public class DEqueueArray {
    //Step 1: Create Dequeue -- set variables
    int front ;
    int rare;
    int size;
    int dequeue[]; // 

    //Step 2 :Constructor
    public DEqueueArray(int size)
    {
        this.size=size;
        dequeue=new int [size];

        //Initally 
        front= -1;
        rare = -1;
    }

    //inser from front 
    public void insertFront(int value)
    {
        //Step : Check Overflow
        if((front==0 && rare==size-1) || front==rare+1)
        {
            System.out.println("Dequeue is over flow ");

        }
        
        //Step 2: if empty isert and element move rare and front
        if(front==-1)
        {
            front=rare=0;
        }
        
        //Step 3:Check circular movement 
        else if (front == 0)
        {
            front=size-1;

        }

        //Step 4: Move front 
        else{
            front--;
        }

        //Setp 5: insert an element
        dequeue[front]=value;

    }

    //Insert from rare
    public void insertFromRare(int value)
    {
        //Step 1 :Check over flow
        if((front==0 && rare ==size-1 ) || (front==rare+1))
        {
             System.out.println("Queue overflow");

        }
        //Step 2: if empty isert and element move rare and front
        if(front==-1)
        {
             front=rare=0;
        }
                
         //Step 3:Check circular movement 
        else if (front == 0)
        {
             front=size-1;
        
        }
    }

    public int deletion()
    {
        if(rare==-1)
        {
            System.out.println("UnderFlow");
            return -1;

        }
        
        int value = dequeue[rare];

        //Step 2 : single elemt 
        if(front==rare)
        {
            front=rare=-1;

        }

        //step 3: circular movement 
        else if(rare==0)
        {
            rare=size-1;
        }
        
        // step 4 : move rare
        else{
            rare--;
        }
        return value;
        
    }

    public int deleteFromFront()
    {
        //Step 1: check underflow
        if(front==-1)
        {
            System.out.println("UnderFlow");
            return -1;

        }

        int value = dequeue[front];

        //step 3 :Single element 
        if(front == rare)
        {
            front=rare=-1;
        }

        //Circular movement
        else if(front==size-1)
        {
            front=0;
        }

        //move front
        else{
            front++;
        }

        return value;
    }

    //Display
    public  void display()
    {
        //Is empty
        if(front==-1)
        {
            System.out.println("Dqueue is empty");
            return ;

        }

        System.out.println("Dqueue :");
        int i=front;
        while (true) {
            System.out.println(dequeue[i]+" ");
            if(i==rare)
            {
                break;
            }
            i = (i+1)% size; // increament
        }
        System.out.println();
    }
}
