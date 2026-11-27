package Arrays;

public class GetDuplicateElement {
    public static int duplicateELement(int arr[] )
    {
        for(int i =0 ;i<arr.length;i++)
        {
            for(int j = i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    return arr[i];
                   
                }
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int arr[]={10,20,50,10,30,60};
        // int arr[]={-100,20,-50,-10,30,60,-10};
        System.out.println(duplicateELement(arr));
    }
}
