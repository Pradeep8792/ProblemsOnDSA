package Arrays;

public class Quick_Sort {
    public static int qucikSort(int arr[],int low , int high)
    {
        int pivot = arr[low];
        int i = low;
        int j = high ;
        
        while (i<j) {

            while (i<= high &&arr[i]<pivot) 
            {
                i++;
            }
            while (j>=low && arr[j]>pivot) {
                
              j--;
            }
            if(i<j)
            {
                int temp  =  arr[i];
                arr[i]= arr[j];
                arr[j]= temp;
            }    
        }
       int  temp = arr[low];
       arr[low]= arr[j];
       arr[j]= temp;
           
    return j;
    
    }
    public static void partition(int arr[],int low, int high)
    {
        while (low<high) {
            int pivotIndex = qucikSort(arr, low, high);
            qucikSort(arr, low, pivotIndex-1);
            qucikSort(arr, pivotIndex+1, high);
        }
    }
    public static void main(String[] args) {
        int arr[]={30,10,50,60};
        partition(arr, 0, arr.length-1);

        for(int i = 0;i < arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    
}
