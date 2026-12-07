package Arrays;
public class Demo
{
    static  void  removeTheZerosFromStarts(int arr[])
    {
        int count=0;
        if(arr==null || arr.length==0)
        {
            System.out.println("Array is empty");
        }
        int index=0;
       
       for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != 0)
            {
                arr[index] = arr[i];
                index++;
            }
        }
        for(int i = index; i < arr.length; i++)
        {
            arr[index] = 0;
            index++;

        }   
    }

    public static void main(String []args)
    {
        int arr[]={0,0,0,1,2,3};
        removeTheZerosFromStarts(arr);
    }
}