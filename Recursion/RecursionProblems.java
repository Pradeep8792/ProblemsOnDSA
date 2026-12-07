package Recursion;

import java.util.Arrays;

public class RecursionProblems {

    public static void printZeroToNnumbers(int number)
    {
            if(number>0)
            {

                System.out.println(number);
                printZeroToNnumbers(number-1);
            } 
    }
      public static void printNtoZero(int number)
    {
        if(10<number)
        {
            System.out.println(number);
            printNtoZero(number+1);
        }
    }



    public static void recurivsePrint(int count)
    {
        if(count==0)
        {
            return;
        }
        System.out.println("Recursion count "+count);
        
        recurivsePrint(count-1);
       
        System.out.println("Recursion count "+count);
        recurivsePrint(count-1);
    }
    
    static int fib(int num)
    {
        if(num<=1)
        {
            return num;
        }
        int preone = fib(num-1);
        int pretwo = fib(num-2);
        int sum = preone+pretwo;
        return sum;
        
    }

    static long fibWithMemoization(int num,long memo[])
    {
        if(num<=1)
        {
            return num;
        }
        if(memo[num]!=-1)
        {
            return memo[num];
        }
        long preone = fibWithMemoization(num-1,memo);
        long pretwo = fibWithMemoization(num-2,memo);
        long sum = preone+pretwo;
        return sum;
        
    }

    static int stepWays(int n)
    {
        if(n<=1)
        {
            return n;
        }
        int oneStepPrev = stepWays(n-1);
        int twoStepPrev = stepWays(n-2);
        int sum= oneStepPrev+twoStepPrev;
        return sum;
    }

     static long stepWaysWithMemoization(int n, long memo[])
    {

        if(n<=1)
        {
            return n;
        }
        if(memo[n]!=-1)
        {
            return memo[n];
        }
        long oneStepPrev = stepWaysWithMemoization(n-1,memo);
        long twoStepPrev = stepWaysWithMemoization(n-2,memo);
        long sum= oneStepPrev+twoStepPrev;
        memo[n]=sum;
        return sum;
    }

     public static void main(String []args)
    {
        // printZeroToNnumbers(5);
        // System.out.println();
        // printNtoZero(0);
        int count=5;
        // recurivsePrint(count);

        
        int result =fib(5);
        System.out.println(result);
        int size = 5;
        long []memo = new long[size+1];
        long []memo1 = new long[size+1];
       Arrays.fill(memo,-1);
       Arrays.fill(memo1,-1);
       System.out.println("Fib : "+fibWithMemoization(size, memo1));

        System.out.println("Steps of ways : "+stepWaysWithMemoization(size,memo));
        
    }
}
