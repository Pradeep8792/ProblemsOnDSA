package Arrays;

public class RecursionDemo {
    static int count=0;;
    public static int  fun(int n )
    {
        count = count+1;
        if(n>0)
        {
            fun(n-1);;
            
        }
        return count;
    }

    static int fact(int num)
    {   
        if(num==1)
        {
            return 1;
        }
        return num * fact(num-1);
    }
    public static void main(String[] args) {
        System.out.println("Count "+fun(3));

        System.out.println("Factorial "+fact(5));
    }
}
