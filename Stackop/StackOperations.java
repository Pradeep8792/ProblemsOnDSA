package Stackop;

public class StackOperations {

    public int size;
    public int top;
    public int []stack;

     StackOperations(int size)
    {
        this.size=5;
        top=-1;
        stack= new int[5];

    }

    boolean isEmpty()
    {
        return top==-1;

    }
    boolean  isfull()
    {
        return top==size-1;
    }

    void push(int value )
    {
        if(isfull())
        {

            System.out.println("Stack is full");
            return ;
        }
        else{
            top++;
            stack[top]=value;

            System.out.println(value+" Inserted into stack");
        }
    }
    int  pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty ");
            return -1;
        }
        else
        {
            int value= stack[top];
            top--;
            return value;
         }
    }

    //stacktop
    int stackTop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty ");
            return -1;
        }
        
        return stack[top] ;
    }

    //peek go to the index just look it 
    int peek(int pos)
    {
        int index= top -pos+1;
        if(index<0 || index>top)
        {
            System.out.println("Invalid index");
            return -1;
        }
        return index;
    }

    //display
    void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("\n Stack elements");
        for(int i=top;i>=0;i--)
        {
            System.out.println(stack[i]);
        }

    }


    
}