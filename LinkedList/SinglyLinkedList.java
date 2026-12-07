package LinkedList;

public class SinglyLinkedList {
    private Node head;
    private int count;

    SinglyLinkedList()
    {
        this.head=null;
        this.count=0;

    }
   public void printAllNodes()
    {
        System.out.println();
        System.out.print("Head ->");
        //1 Null check
        if(this.head==null)
        {
            System.out.print("Null");
            return;
        }
        else
        {
            Node walker =this.head;
            while(walker!=null)
            {
                System.out.print(walker.data+"->");
                walker=walker.next;
            }
            System.out.print("null");
        }
    }

    void insertAtStart(int value )
    {
        Node newNode = new Node(value);
        if(this.head==null){
            // System.out.println(newNode);
            this.head= newNode;
        }
        else{
            newNode.next=this.head;
            // System.out.println(newNode);
            this.head = newNode;
        }
        this.count++;   
    }

    void insertAtEnd(int value)
    {
        Node newNode = new Node(value);
        if(this.head==null){
            // System.out.println(newNode);
            this.head= newNode;
        }
        else
        {
            Node currentNode = this.head;
            while(currentNode.next!=null)
            {
                currentNode=currentNode.next;
            }
            currentNode.next=currentNode;
        }

    }
    void insertAtEnd(Node newNode)
    {
        if(this.head==null){
            // System.out.println(newNode);
            this.head= newNode;
            return ;
        }
        else
        {
            Node currentNode = this.head;
            while(currentNode.next!=null)
            {
                currentNode=currentNode.next;
            }
            currentNode.next=newNode;
        }

    }

    void insertAtAnyPosition(int value , int position)
    {
        
        if(position < 1 || position > this.count+1)
        {
            System.out.println();
            System.out.println("Invalid position");
            return ;
        }
        if(position==1)
        {
            insertAtStart(value);
            return ;
        }
        if(position==this.count+1)
        {
            insertAtEnd(value);
            return ;
        }
        Node currentNode = this.head;
        int count=1;
        Node newNode=new Node(value);

        while(count < position-1)
        {
            currentNode=currentNode.next;
            count++;
        }
        newNode.next=currentNode.next;

        currentNode.next=newNode;
        count++;
    }

    void findKey(int key)
    {
        boolean found=false;
        System.out.println();
        Node walker=this.head;
         if(this.head==null)
        {
            System.out.print("Null");
            return;
        }
        else{
            while(walker!=null)
            {
                if(walker.data==key)
                {
                    found=true;
                    break;
                    
                }
                walker=walker.next;
            }
        }
        if(found)
        {
            System.out.println(key+" Key is present");
        }else{

            System.out.println(key+" Key is not present");
        }
    }

    void skipTheNumbers()
    {
        System.out.println();
        Node walker=this.head;
          if(this.head==null)
        {
            System.out.print("Null");
            return;
        }else
            {
                while (walker!=null) {
                System.out.print(walker.data); 
                walker=walker.next.next;

                }
            }
    }

    //Delete at the begining
    void deleteAtStart()
    {
        if(this.head==null)
        {
            return;
        }
        else{
            //it handle single node and multiple nodes 
            this.head=this.head.next;
            count--;
        }
    }

    void deleteAtEnd()
    {
        if(this.head==null)
        {
            
            return;
        }
        if(this.head.next == null){
            this.head=null;
            return;
        }
        
        Node walker = this.head;

        while(walker.next.next!=null)
        {
            walker=walker.next;
        }
        walker.next=null;
        count--;
    }

    void deleteAtAnyPostition(int position)
    {
        if(position<1 || position >this.count)
        {
            System.out.println("Invalid positon");
            return ;

        }
        if(position==1)
        {
            this.deleteAtStart();
            return ;
        }
        if(position==this.count)
        {
            this.deleteAtEnd();
            return ;
        }
        Node walker = this.head;
        this.count=1;
        while (this.count<position-1) {
            walker=walker.next;
        }
        walker.next=walker.next.next;
        count--;
    }

    void createLoop()
    {
        if(this.head==null)
        {
            return;
        }
        Node lastNode = this.head;
        while(lastNode.next!=null)
        {
            lastNode=lastNode.next;

        }
        lastNode.next=this.head;
    }

    boolean isloopPresent()
    {
        if(this.head==null)
        {
            return false;
        }
        if(this.head.next==null)
        {
            return true;
        }
        if(this.head.next==this.head)
        {
            return true;
        }
        Node slow = this.head;
        Node fast = this.head;
         boolean isLoop=false;
        while(fast!=null  && fast.next!=null)
        {
            if(slow == fast)
            {
               isLoop=true;
               break;
            }
            fast=fast.next.next;
            slow=slow.next;
        }
        return isLoop;
    }

    void findMiddleElement()
    {
        System.out.println();
        if(this.head == null)
        {
            System.out.println("Empty");
            return;
        }
        if(this.head.next==null)
        {
            System.out.println(this.head.data);
        }
        Node slow = this.head;
        Node fast = this.head;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        if(fast.next==null)
        {
            System.out.println(slow.data);
        }
    }

    Node getNodeAtStartAndRemoveIt()
    {
        if(this.head==null)
        {
            return null;
        }
        Node firstNode = this.head;
        this.head = this.head.next;
        this.count--;

        firstNode.next=null;
        return firstNode;
    }

    public static SinglyLinkedList mergeLists(SinglyLinkedList firstList , SinglyLinkedList secondList)
    {
        SinglyLinkedList mergeList = new SinglyLinkedList();
        if(firstList==null && secondList==null)
        {
            return null;
        }
        if(firstList==null)
        {
            return secondList;
        }
        if(secondList==null)
        {
            return firstList;
        }
        while (firstList.head !=null && secondList.head!=null) 
        {
            Node fistNode= null;
            if(firstList.head.data < secondList.head.data)
            {
                fistNode=firstList.getNodeAtStartAndRemoveIt();
                
            }else{

                fistNode=secondList.getNodeAtStartAndRemoveIt();
            }
            mergeList.insertAtEnd(fistNode);      
        }
        SinglyLinkedList unfinished =null;
      if(firstList.head!=null)
      {
            unfinished=firstList;
      }
      else if(secondList.head!=null)
      {
        unfinished=secondList;
      }
      if(unfinished!=null)
      {
        while (unfinished.head!=null) 
        {
            Node newNode=unfinished.getNodeAtStartAndRemoveIt();
            mergeList.insertAtEnd(newNode);
        }
      }
      return mergeList;
    }  
}
