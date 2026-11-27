package Arrays;


public class ArrayProblem {
    //Write a function which finds the sum of numbers ending with four 
    //from an integer array

    public static  int getSumOfNumberEndingWithADigit(int nums[],int digit)
    {
        if(nums == null || nums.length==0)
        {
            System.out.println("Array  is null");
            return -1;
        }
        int arraySum = 0,sum=0;
       
        for(int i = 0 ; i < nums.length; i++)
        {
            arraySum= arraySum+nums[i];
            if(nums[i]%10 == digit)
            {
                sum= sum+nums[i];
            }
        }

        return sum;
    }


    //Your given a sorted integer array with given a duplicate elements update the array in place such that it has only unique elememts
    public static void  removeDuplicatesELementInArray(int nums1[])
    {   
        int writeIndex=0;
        int readIndex= 1 ;
        if(nums1 == null  )
        {
            return ;
            
        }
        if(nums1.length==1)
        {
            return ;
        }
        for(  ; readIndex < nums1.length;readIndex++)
        {
            if(nums1[readIndex]== nums1[readIndex-1])
            {
                continue;
            }
            else
            {
                nums1[writeIndex]=nums1[readIndex-1];
                writeIndex++;
            }
        }
        nums1[writeIndex]=nums1[nums1.length-1];
        writeIndex++;
        while (writeIndex < nums1.length) {
            nums1[writeIndex]=0;
            writeIndex++;
        }   
        while (writeIndex==0) {
            nums1[writeIndex]=nums1[0];
            writeIndex++;
        }
        
        
    }
    
    static void printArrayElements(int nums1[])
    {
        for(int i  = 0 ;i < nums1.length;i++)
        {
            System.out.println(nums1[i]);
        }
    }
    
    public static void main(String[] args) {
        int nums[]={10,04,689,14,879};
        int digit =  4;

        //System.out.println("Sum of array elements ends with "+digit+ " is : "+getSumOfNumberEndingWithADigit(nums, digit));

        // int nums1[]={10,10,20,20,30,30,40,40};
        // int nums1[]={0,0,0,1,1,2,3,4};
        // int nums1[]={10,20,30,40,50,60,70};
        int nums1[]={-10,10,20,30,40,50,60};
        // int nums1[]={1};
        // int nums1[]={0,0,0,0,0,0,0};
        // int nums1[]=null;
        removeDuplicatesELementInArray(nums1);
        printArrayElements(nums1);
    }
}
