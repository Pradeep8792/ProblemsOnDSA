package Arrays;

public class LinearSearch {
    
    public void linearSearch(int arr[],int key )
    {
        
        for(int i= 0;i < arr.length;i++ )
        {
            if(arr[i]==key)
            {
                System.out.println("ELement found ");
                break;
            }else
            {
                System.out.println("Element not found");
                break;
            }

        }
    }

    public boolean searchElement(int arr[],int key)
    {
        boolean found = false;
        for(int i = 0;i< arr.length;i++)
        {
            if(arr[i]==key)
            {
                found= true;
                break;

            }
            else
            {
                found= false;
                
            }
        }
        return found;
    }
    public static void main(String[] args) {
       LinearSearch obj = new LinearSearch();
       int arr[]={10,20,30,40,50};
       obj.linearSearch(arr, 222);

       if(obj.searchElement(arr,10)==true)
       {
        System.out.println("Element found");
    }else
        {
           System.out.println("Element Not  found");

       }
    }
}
