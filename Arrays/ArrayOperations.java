package Arrays;
public class ArrayOperations
{
    //Blue print
    int [] array;
    int length;
    int rigthIndex;//Size of the array = number of elements in an array

    public ArrayOperations()
    {
        length=5;
        array = new int[length];
        rigthIndex=0;

    }

    public void insertAtEnd(int value)
    {
        
        //Array is full
        if(rigthIndex==length)
        {
            System.out.println("Array is fulll");
            return ;
        }else{
            array[rigthIndex]= value;
            rigthIndex ++;
        }
    }  
        //Insert at start
        public void insertAtStart(int value)
        {
            //Array is full
            if(rigthIndex==length)
            {
                System.out.println("Array is fulll");
                return ;
            }else{
                //shift elements
                for(int i = rigthIndex-1;i>=0;i--)
                {
                    array[i+1]=array[i];
                }
                // insert
                array[0]=value;
                rigthIndex++;// increase  size at have u insert one extra element 
            }

        }

        //insert at any position
        public void insertAtAnyPosition(int value, int position)
        {
            if(rigthIndex==length)
            {
                System.out.println("Array is full");
                return ;
            }
            if(position<=0 || position>rigthIndex)
            {
                System.out.println("invalid pos");
            }
            for(int i = rigthIndex;i>=position-1;i++)
            {
                array[i+1]=array[i];

            }
            array[position]=value;
            rigthIndex++;
        }
       

    //===========Delation==========
    //Delete at end
    public void deleteFromEnd()
    {
        if(array.length==0)
        {
            System.out.println("Array is empty");
            return ;
        }
        rigthIndex--;
        array[rigthIndex]=0;
    }

    //Delete from start
    public void deleteFromStart()
    {
         if(array.length==0)
        {
            System.out.println("Array is empty");
            return ;
        }
        for(int i  =0 ;i<rigthIndex-1;i++)
        {
            array[i]=array[i+1];
        }
        rigthIndex--;
        array[rigthIndex]=0;

    }

    // delete at any position
    public void deleteAtAnyPosition(int position)
    {
          if(array.length==0)
        {
            System.out.println("Array is empty");
            return ;
        }
        if(position <0 || position>rigthIndex)
        {
            System.out.println("Invalid postion");
            return ;
        }
        for(int i = position;i<rigthIndex-1;i++)
        {
            array[i]=array[i+1];
        }
        rigthIndex--;
        array[rigthIndex]=0;

    }
    public void printELements()
    {
        System.out.println("Index \t value");
        for(int i = 0;i< length;i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("size "+rigthIndex);
        System.out.println();
    }
    

    public static void main(String[] args) {

        ArrayOperations myArray = new ArrayOperations();
        System.out.println("Initial array");

        myArray.printELements();
        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);
        myArray.insertAtEnd(30);
        myArray.insertAtEnd(40);
        myArray.insertAtEnd(50);
        // myArray.printELements();
        // myArray.insertAtEnd(20);
        // myArray.printELements();
        // // myArray.insertAtAnyPosition(333, 0);
        // myArray.printELements();

        // myArray.deleteFromEnd();
        System.out.println("After delete");
        myArray.printELements();
        
        // myArray.deleteFromStart();
        myArray.printELements();
        myArray.deleteAtAnyPosition(2);
        myArray.printELements();


    }
}