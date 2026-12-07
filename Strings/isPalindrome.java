package Strings;
//Palindromel leetcode --125 -- valid palindrome
//Approch 1: Reverse string 
// class used :String Builder
//Reason : Less object and there is a direct method to reverse a string Builder
//Time complexity : O(n)
//Space complexity : O(n)


public class isPalindrome {

    //Test on string
    static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("Input :"+input);
        System.out.println("Output :"+answer);
    
    }
    //Logic part 
    static boolean isPalindrome(String input)
    {
        //Step 1:-- Convert everything to lower case
        input=input.toLowerCase();

        //Step2 :--keep only letters and digits
        // ignore spaces , commas, fullstops, colon
        String cleaned ="";
        for(int i=0;i<input.length();i++)
        {
            if(Character.isLetterOrDigit(input.charAt(i)))
            {
                cleaned=cleaned+input.charAt(i);
            }
        }
        return true;
    }


    //Approch2 
     static void testPalindrome1(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("Input :"+input);
        System.out.println("Output :"+answer);
    
    } 
    static boolean isPalindrome1(String input)
    {
         //Step 1:-- Convert everything to lower case
        input=input.toLowerCase();

        StringBuilder cleaned = new StringBuilder();

        for(int i=0;i<input.length();i++)
        {
            char currentCharacter= input.charAt(i);
            if(Character.isLetterOrDigit(currentCharacter))
            {
                cleaned.append(currentCharacter);
            }
        }

        // reverse 
        StringBuilder reversebuilder = new StringBuilder();
        reversebuilder.reverse();

        //compare both strings
        return  cleaned.toString().equals(reversebuilder.toString());

    }

    //Approach 3 
    //Use string and two pointers only traversal is requiers
    //time : O(n)
    //Space : O(n)
       static void testPalindrome3(String input)
    {
        boolean answer = isPalindrome(input);
        System.out.println("Input :"+input);
        System.out.println("Output :"+answer);
    
    } 
    static boolean isPalindrome2(String input)
    {
        input=input.toLowerCase();
        int left=0;
        int right=input.length()-1;
        while (left<right) {


            //Ignore specail character form left 
            while (left<right && !Character.isLetterOrDigit(input.charAt(left))) {
                left++;
            }
            
            //Ignore from right
            while(left<right && !Character.isLetterOrDigit(input.charAt(right)))
            {
                right--;
            }

            //Compare characters
            if(input.charAt(left) != input.charAt(right))
            {
                return false;
            }
            
            // move both 
            left++;
            right--;
        }
        return false;
    }



    public static void main(String[] args) {

        //Approach 1
        // testPalindrome("Madam");
        // testPalindrome("madam");
        // testPalindrome("123456");
        // testPalindrome("hello");
        // testPalindrome("A man , A plan , a canel : Panama");
        // testPalindrome("racea car");
        // testPalindrome("A@1234");

        //Approach 2
         testPalindrome1("Madam");
        testPalindrome1("madam");
        testPalindrome1("123456");
        testPalindrome1("hello");
        testPalindrome1("A man , A plan , a canel : Panama");
        testPalindrome1("racea car");
        testPalindrome1("A@1234");


        //Approach 3
         isPalindrome2("Madam");
        isPalindrome2("madam");
        isPalindrome2("123456");
        isPalindrome2("hello");
        isPalindrome2("A man , A plan , a canel : Panama");
        isPalindrome2("racea car");
        isPalindrome2("A@1234");

        
    }
}
