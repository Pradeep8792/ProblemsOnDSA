package StackUsingLinkedList;

public class StackLinkedList {
    Node top;

    StackLinkedList()
    {
        top=null;
    }
    //Push

    public  void push(int value)
    {
        Node newNode = new Node(value);

        newNode.next=top;
        
        top=newNode;

        System.out.println(value+" : Pushed");

    }
    public int  pop()
    {
        if(isEmpty())
        {
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value;
    }

    //Peek return top element 
    public int peek()
    {
        if(isEmpty())
        {
            return -1;
        }
        return top.data;
    }

    //peek at position starts from 1 
    //pos start from 1 (top = pos1)
    public int peek(int position)
    {
        if(position<=0)
        {
            System.out.println("Invalid position");
            return -1;
        }
        Node temp = top;
        int count =1;

        while (temp!=null && count<position) {
            temp=temp.next;
        }
        if(temp==null)
        {
            System.out.println("Position doesnot exist");
            return -1;
        }
        return temp.data;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return top==null;
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
        }
        System.out.println("Top");
        Node temp = top;
        while (temp !=null) {
            System.out.println("["+temp.data+"]");
            System.out.println("----------");
            temp=temp.next;
        }
    }
}
