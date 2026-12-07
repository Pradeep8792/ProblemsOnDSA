package Strings;
//DEcode compressed String
//input : a2b3c4
// output: aabbbcccc
// use : string builder  parsing 


public class DecodeCompressedString {

    //test method 
    static void testDecode(String input)
    {
        System.out.println("Input :"+input  );
        System.out.println("Result :"+testDecode(input));
    }
    
    static String testDecode(String input)
    {
        StringBuilder answer = new StringBuilder();
        for(int i=0;i<input.length();i=i+1)
        {
            char currentChar = input.charAt(i);

            // read digit
            int number = input.charAt(i+1)-'0';//parsing convert onr fromate to another 
            // number*10+charata(i)
            //append
            for(int count=0;count<=number;count++)
            {
                answer.append(currentChar);
            }
        }
        return  answer.toString();
        
    }
    public static void main(String[] args) {
        testDecode("a2b3c4");
        testDecode("x1y5");
        testDecode("m2n3");
    }
    
}
