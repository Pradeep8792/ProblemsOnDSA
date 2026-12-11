package QueueUsingArray;

public class QueueArray {
   int size;
   int front;
   int rare;
   int [] queue;
   QueueArray(int size)
   {
        this.size=size;
        queue = new int [size];

        front=-1;
        rare=-1;
   }

   //enqueue
   public void enqueue(int value)
   {
        if(isFull())
        {
            System.out.println("Queue is full");
            return ;
        }
        rare++;
        queue[rare]=value;
        System.out.println(value+" Inserted");
   }
   //dequeue
   public int dequeue()
   {
        if(isEmpty())
        {
            System.out.println("Queue is empty ");
            return -1;
        }
        front++;
        return queue[front];
   }
   
   //isEmpty
   public boolean isEmpty()
   {
        return front==rare;
   }
   public boolean isFull()
   {
        return rare ==size-1;
   }

    public int first()
    {
        if(isEmpty())
        {

            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front+1];

    }
    public int last ()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;

        }
        return queue[rare];
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return ;
        }
        System.out.println("Front");
        for(int i= front+1;i<=rare;i++)
        {
            System.out.println(queue[i]);
            System.out.println("----------");
        }
        System.out.println("Rear");
    }
}
