package Arrays;

public class BinarySearch {
    public int  binarySearch(int arr[],int key)
    {
        if(arr == null)
        {
            System.out.println("Array refrence is null");
            return -1;
        }
        if(arr.length==0)
        {
            System.out.println("Array is empyt ");
            return 0;
        }

        int left= 0;
        int right = arr.length;
        while (left<right) {
            int mid = left+(right-left)/2;
            if(arr[mid] == key)
            {
                System.out.println("Found");
                return mid;

            }
            else if(key <arr[mid])
            {
                right = mid+1;
                
            }
            else{
                left = right-mid;
            }
            
        }
        return  -1 ;
    }

    public static void main(String [] args)
    {
        BinarySearch obj = new BinarySearch();
        int arr[]={10,20,30,40,50,60};
        int index =obj.binarySearch(arr, 20);
        if(index!=-1)
        {
            System.out.println("Element is found at "+(index+1));
        }
        else{
            System.out.println("ELement not found");
        }
    }


}
