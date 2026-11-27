package Arrays;

public class BinarySearchingTechnique {
    public static int binarySeach(int arr[], int target)
    {
        int left = 0;
        int right = arr.length-1;
        int mid =  left + (right-left)/2;
        while(left<right)
        {
            if(target==mid)
            {
                return mid;
            }
            else if(arr[mid]>target)
            {
                left -- ;
            }
            else
            {
                right++;
            }
        }
            return 0;

    }
}
