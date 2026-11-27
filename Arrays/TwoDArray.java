package Arrays;

public class TwoDArray {
    public static void twoDArrayTraversal(int arr[][])
    {
        for(int rows = 0 ;rows<arr.length;rows++)
        {
            for(int cols=0;cols<arr[0].length;cols++)
            {
                System.out.print(arr[rows][cols]+" ");
                
            }
            System.out.println();
        }
    }
    //Print address of the matrix
    public static void  printAddress(int arr[][])
    {
        System.out.println(arr);
    }

    public  static void printRowAddress(int [][] arr)
    {
        for(int rows=0;rows<arr.length;rows++)
        {
            System.out.print(arr[rows]+" ");
        }
    }
    public static void printColumnAddress(int arr[][])
    {
        for(int i = 0 ;i < arr.length;i++)
        {
            for(int j = 0;j<arr[0].length;j++)
            {
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
    }

    public static void printRowsCount(int [][]arr)
    {
       System.out.println("Row length : "+arr.length);
    }
    public static void printColumnCount(int [][]arr)
    {
       System.out.println("Column length : "+arr[0].length);
    }

    public static void  printFirtsRows(int [][]arr)
    {
       int i = 0;
        for(int col = 0 ; col<arr[0].length;col++)
        {
            System.out.print(arr[i][col]);
        }
        
    }
    public static void printFirstColumn(int [][] arr)
    {
        int  j = 0 ;
        for(int i = 0 ;i < arr.length;i++)
        {
            System.out.println(arr[i][j]);
        }
    }

    public static void printLastRow(int arr[][])
    {
        
        for(int i = 0 ;i <  arr.length;i++)
        {
            System.out.print(arr[arr.length-1][i]);
        }
    }
    public static void pintLastColumn(int arr[][])
    {
        for(int i = 0 ; i <  arr.length;i++)
        {
            System.out.println(arr[i][arr.length-1]);
        }
    }

    public static void printDiagnoalElements(int arr[][])
    {
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ; j < arr[i].length;j++)
            {
                if(i==j)
                {
                    System.out.print(arr[i][j]+" ");
                }
                if(i!=j)
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }

    public static void printSecondaryDiagonalElements(int arr[][])
    {
        int col =arr.length-1;
        int row=0;
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ;j <  arr[i].length;j++)
            {
                if(i==row && j==col)
                {
                    System.out.print(arr[i][j]);
                    row++;
                    col--;
                }
                if(i!=row || j!=col )
                {
                    System.out.print(" ");
                   
                }    
            }
            System.out.println();
        }
    }
    public static void printX(int arr[][])
    {
        int col =arr.length-1;
        int row=0;
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ;j <  arr[i].length;j++)
            {
                if((i==row && j==col)  )
                {
                    System.out.print(arr[i][j]);
                    row++;
                    col--;
                }
                
                if(i==j )
                {
                    System.out.print(arr[i][j]);
                
                }
               
                if((i!=row && j!=col ) || (i!=j))
                {
                    System.out.print(" ");   
                }    
            }
            System.out.println();
        }
    }


    public static int  getSumOfElements(int arr[][])
    {
        int sum = 0 ;
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ;j<arr[i].length;j++)
            {
                sum=sum+arr[i][j];
            }
        }
        return sum;
    }

    public static int  getMax(int arr[][])
    {
        int max= arr[0][0];
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ;j < arr[i].length;j++)
            {
                if(arr[i][j]>max)
                {
                    max=arr[i][j];
                }
                    
                   
            }
        }
        return max;
    }
    public static int  getMin(int arr[][])
    {
        int min= arr[0][0];
        for(int i = 0 ; i < arr.length;i++)
        {
            for(int j = 0 ;j < arr[i].length;j++)
            {
                if(arr[i][j]<min)
                {
                    min=arr[i][j];
                }
                    
                   
            }
        }
        return min;
    }

    public static int[] getOddAndEvenCount(int arr[][])
    {
        int evenCount=0;
        int oddCount=0;
        for(int i = 0 ;i <  arr.length;i++)
        {
            for(int j = 0;j<arr[i].length;j++)
            {
                if(arr[i][j]%2==0)
                {
                    evenCount++;
                }
                if(arr[i][j]%2 !=0)
                {
                    oddCount++;
                }
            }
        }
        return new int[]{evenCount,oddCount};
    }

    public static boolean isKeyIsPresent(int  arr[][], int key )
    {
        boolean found = false;
        for(int i = 0;i<arr.length;i++)
        {
            for(int j = 0;j<arr[i].length;j++)
            {
                if(arr[i][j] == key)
                {
                    found=true;
                    break;
                }
               
            }
        }
        return found;

    }

    static int[] getMainDiagonal(int arr[][])
    {
        int mainDiagonalSum =0;
        int secondaryDiagonalSum=0;
        int row=0;
        int col=arr.length-1;
        for(int i = 0 ;i< arr.length;i++)
        {
            for(int j = 0 ;j < arr[i].length;j++)
            {
                if(i==j)
                {
                    mainDiagonalSum=mainDiagonalSum+arr[i][j];
                }
                // if(i+j==arr.length-1)
                // {
                //     secondaryDiagonalSum=secondaryDiagonalSum+arr[i][j];
                // }
                if(i==row && j==col)
                {
                    secondaryDiagonalSum=secondaryDiagonalSum+arr[i][j];
                    row++;
                    col--;
                }
            }
        }
        return  new int[]{mainDiagonalSum,secondaryDiagonalSum};
    }

    public static void reverseRow(int arr[][])
    {
        for(int i= 0 ;i < arr.length;i++)
        {
            for(int j =arr[i].length-1;j>=0;j--)
            {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }


    }

    public static void reverseRowUsingSWapinTechnique(int arr[][])
    {
        for(int i= 0 ;i < arr.length;i++)
            {
               int left= 0;
               int right= arr.length-1;
            for(int j =0;j<arr[i].length;j++)
            {
               while (left<right) {
                    int temp =  arr[i][left];
                     arr[i][left]=arr[i][right];
                     arr[i][right]=temp;
                     left++;
                     right--;
               }
               System.out.print(arr[i][j]);
            }
            System.out.println();         
        }
    }

   public static int maximumWealth(int[][] accounts) {
        int b[]= new int [accounts.length];
        int k=0;
        int sum=0;
        for(int i = 0 ;i<accounts.length;i++)
        {
            for(int j = 0 ;j<accounts[i].length;j++)
            {
              sum=sum+accounts[i][j];
            }
            b[k]=sum;
            k++;

        }
        int largest=b[0];
        for(int index =0;index<b.length;index++)
        {
            if(b[index]>largest)
            {
                largest=b[index];
            }
        }
        
        return largest;
    }

    public static void  printBoundaryElements(int arr[][])
    {
        System.out.println("============");
        
        for(int i = 0;i<arr.length;i++)
        {   

            for(int j =0;j<arr[i].length;j++)
            {
             
                // if((i>0 && i<arr.length-1)&& (j>0 && j<arr.length-1))
                // {
                //     System.out.print("  ");
                //     continue;
                // }else

                //     {
                //         System.out.print(arr[i][j]+" ");
                //     }

                if(i==0 || i==arr.length-1 || j==0 || j==arr.length-1)
                {
                    System.out.print(arr[i][j]+" ");
                }

            }
            System.out.println();
        }
        
    }

    static void printCornerElements(int arr[][])
    {   System.out.println("====PrintCorner=======");
        for(int i = 0;i<arr.length;i++)
        {
            for(int j =0;j<arr[i].length;j++)
            {
                if((i==0 || i==arr.length-1 ) && (j==0 || j==arr[i].length-1))
                {
                    System.out.print(arr[i][j]+" ");
                }

            }
            System.out.println();
        }
    }

    //Inplace
    static void transposeMatrix(int arr[][])
    {
        System.out.println("=======Transpose matrix==========");
        int result[][] = new int [arr[0].length][arr.length];
        for(int i = 0 ;i < arr.length;i++)
        {
            for(int j = 0 ;j<arr[i].length;j++)
            {
                result[j][i]=arr[i][j];
            }
        }
        for(int i= 0 ;i<result.length;i++)
        {
            for(int j=0;j<result[i].length;j++)
            {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }

    static void matrixMultiply(int a[][] ,int b[][])
    {
        System.out.println("========Matrix multiplication===========");
        int result[][]=new int [a.length][a[0].length];
        for(int i=0;i<a.length;i++)
        {
            for(int j = 0 ;j<b[0].length;j++)
            {
                for(int k = 0; k<a[0].length;k++)
                {   
                    result[i][j]+=a[i][k]*b[k][j];
                }
            }
        }
        for(int i=0;i<result.length;i++)
        {
            for(int j=0;j<result[i].length;j++)
            {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int[][] flipAndInvertImage(int[][] image) {
        System.out.println("==========Flip image===========");
        for(int i =0;i<image.length;i++)
        {
            int left=0;
            int right=image.length-1;
            for(int j=0;j<image[i].length;j++)
            {
                while(left<right)
                {
                    int temp=image[i][left];
                    image[i][left]=image[i][right];
                    image[i][right]=temp;
                }
            }
        }
        for(int i=0;i<image.length;i++)
         {
            for(int j =0;j<image[i].length;j++)
            {
                System.out.print(image[i][j]+" ");
            }
            System.out.println();
         }


            for(int i=0;i<image.length;i++)
            {
                for(int j=0;j<image[i].length;j++)
                {
                    if(image[i][j]==0)
                    {
                        image[i][j]=image[i][j]-1;
                    }
                    if(image[i][j]==1)
                    {
                        image[i][j]=1-image[i][j];
                    }
                }
            }
        return image;
        
    }
    
    public static void main(String[] args) {
        int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
        int b[][]= {{1,2,3},{4,5,6},{7,8,9}};
        int d[][]= {{1,0,0},{0,1,0},{0,0,1}};
        int c[][]= {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
        System.out.println("Matrix");
        twoDArrayTraversal(arr);

        System.out.println();

        System.out.println("Refrence variable address");
        printAddress(arr);

        System.out.println();

        System.out.println("Rows address");
        printRowAddress(arr);

        System.out.println();
        System.out.println("Cols addres");
        printColumnAddress(arr);

        System.out.println();
        printRowsCount(arr);

        System.out.println();
        printColumnCount(arr);

        System.out.println();
        printFirtsRows(arr);

        System.out.println();
        printFirstColumn(arr);

        System.out.println();
        System.out.println();
        printLastRow(arr);

        System.out.println();
        printFirstColumn(arr);

        System.out.println();
        printDiagnoalElements(arr);

        System.out.println();
        printSecondaryDiagonalElements(arr);

        System.out.println();
        printX(arr);

        //Sum of array elements
        System.out.println();
        System.out.println("Sum:"+getSumOfElements(arr));

        //max 
        System.out.println();
        System.out.println("Max :"+getMax(arr));

        //min
        System.out.println();
        System.out.println("Min :"+getMin(arr));

        int result[]=getOddAndEvenCount(arr);
        System.out.println("Even : "+result[0]);
        System.out.println("Odd : "+result[1]);

        System.out.println();
        boolean res= isKeyIsPresent(arr, 8);
        if(res)
        {
            System.out.println("Element is found ");
        }
        else
        {
            System.out.println("ELement is not found ");
        }
       
        int re[]=getMainDiagonal(arr);
        System.out.println("Sum of main Diagonal :"+re[0]);
       
        System.out.println("Secondary of main Diagonal :"+re[1]);
         reverseRow(arr);

         reverseRowUsingSWapinTechnique(arr);

         int lar=maximumWealth(arr);
         System.out.println("Largest:"+lar);

         printBoundaryElements(b);
         printCornerElements(b);

         transposeMatrix(b);

         matrixMultiply(arr,d);

         int image[][]={{1,1,0,0},{1,0,0,1},{0,1,1,1},{1,0,1,0}};
         int resu[][]=flipAndInvertImage(image);
         for(int i=0;i<resu.length;i++)
         {
            for(int j =0;j<resu[i].length;j++)
            {
                System.out.print(resu[i][j]+" ");
            }
            System.out.println();
         }
         
    }
}
