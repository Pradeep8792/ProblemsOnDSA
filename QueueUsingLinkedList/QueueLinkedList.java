package QueueUsingLinkedList;

// Queue implementation using linked list 
// Insertation -- rare
//Delation -- front
//Time complexity
// Enqueue - O(1)
// Dequeue -O(1)
// peek -- O(1)
// isEmpty -- O(1)
// Display -- O(n)

// Space comp -- onde node uses O(1)  space 
// Therefore total space used is O(n)
public class QueueLinkedList {
    
    Node front;//null
    Node rare ; // null

    QueueLinkedList()
    {
        front = null;
        rare=null;
    }

    public boolean isEmpty()
    {
        return front== rare;
    }

    //enqueue -- insert
    public  void enqueue(int value)
    {
        // Setp 1: create a node
        Node newNode = new Node(value);

        // Step 2 : check if isEmpty
        if(isEmpty())
        {
            front=newNode;
            rare=newNode;
            
        }

        //Step 3 : Queue is alrady a many nodes
        else
        {
            //Connect last node to new node
            rare.next=newNode;

            // move rare
            rare=newNode;
        }
        System.out.println("Inserted :"+value);
    }

    // Dequeue -- delete === Delete from front 
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty ");
            return -1;
        }
        
        //Step 2: Store deleted value
        int value = front.data;

        //Step 3: Move front 
        front = front.next;

        //Step 4 : if queue became empty rare also shoud point to null
        if(front==null) // queue is empty
        {
            rare = null; // to establish a  grabage colllector 
        }
        
        return value;
    }

    // peek() 
    public  int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty ");
            return -1;

        }
        return front.data;
    }

    //Display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return ;
        }
        Node temp = front;

        System.out.print("Front -> ");

        while (temp!=null) {
            System.out.println(temp.data);
            if(temp.next!=null)
            {
                System.out.print("->");
            }
            temp=temp.next;
        }
        System.out.print(" <- Rear");
    }
}
