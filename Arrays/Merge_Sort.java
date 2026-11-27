package Arrays;

public class Merge_Sort {
     public static void mergeSort(int arr[],int low , int high )
     {
        if(low>=high)
        {
            return ;
        }
        int mid =  low+(high-low)/2;
        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr,low,mid,high);
     }
     public  static void merge(int arr[], int low, int mid,int high)
     {
        int i =low;
        int j= mid+1;
        int k  = 0;
        int b[]=new int [high-low+1];
        while(i<= mid && j <= high)
        {
            if (arr[i]<arr[j]) 
            {
                b[k]=arr[i];
                i++;
            }
            else 
            {
                b[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i <= mid) 
        {
            b[k] = arr[i];
            i++;
            k++;
        }
        while (j <= high) 
        {
            b[k] = arr[j];
            j++;
            k++;
        }
        for (int index = 0; index < b.length; index++)
        {
            arr[low + index] = b[index];
        }

        for(int p = 0 ;p<arr.length;p++)
        {
            System.out.println(arr[p]);
        }
        
    }

     public static void main(String[] args) {
        int arr[]={10,50,20,60,80,1,100};

        mergeSort(arr,0,arr.length-1);
     }
}
