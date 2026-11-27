package Arrays;

public class Sorting {

    public void selectionSort(int a[])
    {
        int minindex=0;
        for(int i = 0;i < a.length;i++)
        {
             minindex=i;
            for(int j = i+1; j<a.length;j++)
            {
                if(a[minindex]>a[j])
                {
                    a[minindex]=a[j];
                    int temp=a[minindex];
                    a[j]=temp;
                }   
            }
            System.out.print("index"+i);
            // System.out.println();  
            printArray(a);
            // System.out.println("Minindex"+minindex);
        }
    }

    public void printArray(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    
    public static void main(String[] args) {
        /*int ar[]={0 , 100 , -10,-50,20};
        int a[]={10,20,30,40,50,1,100};
        for(int i = 0 ;i < ar.length ; i++)
        {
            for(int j = 0;j<ar.length-1-i;j++)
            {
                if(ar[j+1]>ar[j])
                {
                    int temp= ar[j];
                    ar[j]=ar[j+1];
                    ar[j+1]=temp;
                }
            }
        }
        for(int i=0;i<ar.length;i++)
        {
            System.out.println(ar[i]);
        }*/
        int a[]={10,20,30,40,50,1,100};

        Sorting obj = new Sorting();
        System.out.println("Selection sort");
        obj.selectionSort(a);
        obj.printArray(a);
        

    }
}
