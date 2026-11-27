package Arrays;

public class SelectionSort {
    int [] Selection_Sort(int arr[])
    {
        for(int i =1;i<arr.length;i++)
        {
            int key  = arr[i];
            for(int j = i-1;j>=0;j--)
            {
                if(arr[j]>key)
                {
                    arr[j+1]=arr[j];
                }
                else{

                    break;
                }
                arr[j]=key;
            }
        }
        return arr;
    }


    void count(int [] arr)
    {   
        for(int i = 0;i<arr.length-1;i++)
            {
            int count1=0;
            int key = arr[i];
            for(int j = 0;j<arr.length;j++)
            {
                if(key >arr[i+1])
                {
                    count1++;
                }
            }
            System.out.println("Count"+count1);
        }
    }

     public int largestAltitude(int[] gain) {
        int sum[]= new int [gain.length+1];
        int j=0,sum1=0;
        for(int  i =0 ;i<gain.length;i++)
        {
            sum1=sum1+gain[i];
            sum[j]=sum1;
            j++;
        }
        int largest= sum[0];
        for(int k = 1;k<sum.length;k++)
        {
            if(largest<sum[k])
            {
                largest=sum[k];
            }
        }
        System.out.println("=============");
        for(int i =0;i<sum.length;i++)
        {
            System.out.println(sum[i]);
        }
        return 0;
    }

    public int findMaxConsecutiveOnes(int[] nums) 
    {
        int count=0,count1=0;
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i]==1)
            {
                count++;
                
            }
            else{

                count=0;
            }
            // if(count==0)
            // {
            //     count=0;
            // }
            // if(nums[i]==0)
            // {
            //     count1++;
            //     // break;
            // }
            // else
            // {

            //     count1=0;
            // }
        }
        System.out.println("Count"+count);
        return 0;
        
    }
    public static void main(String[] args) {
        // int arr[]={8,1,2,2,3};
        SelectionSort obj = new SelectionSort();
        // int [] result=obj.Selection_Sort(arr);
        // for(int i =0;i<result.length;i++)
        // {
        //     System.out.println(result[i]);
        // } 

        // obj.count(arr);
        // int arr1[]={-5,1,5,0,-7};
        // obj.largestAltitude(arr1);
        int bi[]={0,1,1,0,1,1,1};
        int bi1[]={1,0,1,1,0,1};
        obj.findMaxConsecutiveOnes(bi1);

    }
}
