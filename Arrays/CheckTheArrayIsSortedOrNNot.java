package Arrays;
public class CheckTheArrayIsSortedOrNNot
{
    public static boolean findSortedOrNot(int []a)
    {
        if(a==null  || a.length==0)
        {
            return false;
        }
        for(int i =0;i<a.length-1;i++)
        {
            if(a[i]>a[i+1] && a[i]<a[i+1])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String args[])
    {
        // int ar[]={10,20,30,40,50022,60};
        //  int ar[]={60,50,40,30,10,9};
        // int ar[]={0,1,0,2,0,3};
        // int ar[]={-1,0,1,2,3,4};
        //int ar[]={0,5,8,111,2};
        int ar[]={0,5,8,111,2};
        if(findSortedOrNot(ar))
        {
            System.out.println("Sorted array ");
        }
        else
        {

            System.out.println("Not array ");
        }
    }
}