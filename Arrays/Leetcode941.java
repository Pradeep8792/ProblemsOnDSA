package Arrays;

public class Leetcode941 {

    public static boolean mountain(int []arr)
    {
        boolean valid = false;
        int largest=  arr[0];
        int i ;
        for( i = 0 ; i < arr.length;i++)
        {
            if(arr[i]>largest)
            {
                largest=i;
            }
            // if((arr[i]<arr[i+1]&& largest<arr[i]) || (arr[i]>arr[i+1] && largest>arr[i]))  
            // {
            //     valid= true;
            // }
              
        }
      
        for(int index = 0 ; index <=largest;index++)
        {
            if(arr[index]>=arr[index+1])
            {
                valid=true;
            }
        }
        for(int index = largest ; index <  arr.length-1;index++)
        {
            if(arr[index]<=arr[index+1])
            {
               valid=true;
            }
        }
        return valid;
    }
    public static void main(String[] args) {
        int arr[]={0,1,2,3,4,5,4,3,2,1,0};
        boolean bool=mountain(arr);
        System.out.println(bool);
    }
}

