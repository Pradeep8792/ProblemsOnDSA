package Strings;

public class StringsProblems {
    public static void demo1()
    {
        //print
          char ch='A';
        System.out.println(ch);
       
        System.out.println((int)ch);
    }
    public static void demo2()
    {
        char ch='A';
        System.out.println(ch);
        System.out.println((char)((char)ch+1));
        System.out.println();
    }
    public static void demo3()
    {
         char ascich=35;
         //Assign
        System.out.println(ascich);
    }
    //Task 4 back to B

    //Uppercase to lower case 
    public static void lowerCase()
    {
        int ch='A';
        System.out.println((char)(ch+32));
    }
    static void charArrayDemo()
    {
        char []ch= new char[5];
        for(int i =0;i<ch.length;i++)//without loop also we can print 
        {
            System.out.print((int)ch[i]+" ");
        }
    }
    static void charArrayDemo1()
    {
        char []ch={'A','B','C'};
        for(int i =0;i<ch.length;i++)
        {
            System.out.print(ch[i]+" ");
        }
        System.out.println();
        System.out.println("Lenght :"+ch.length);
    }
    static void demo4()
    {
        char []ch={65,66,67,68};
         for(int i =0;i<ch.length;i++)
        {
            System.out.print(ch[i]+" ");
        }
    }
    static void partialIntiilization()
    {
        char[] temp=new char[5];
        temp[0]='A';
        temp[1]='B';
        for(int i = 0;i<temp.length;i++)
        {
            System.out.println(temp[i]);
        }
    }
    static void stringDemo()
    {
        String name ="Algortihms";
        System.out.println(name);
        System.out.println(name.length());
    }
    static void printEvenIndices()
    {
        char[]ch={'A','B','C','D'};
        for(int i=0;i<ch.length;i++)
        {
            if(i%2==0)
            {

                System.out.println(ch[i]);
            }
        }
    }
    static void printEvenIndicesOnString()
    {
        String temp="Hello";
        for(int i=0;i<temp.length();i++)
        {
            if(i%2==0)
            {

                System.out.println(temp.charAt(i));
            }
        }
    }



    //Take input character array 
    //#1.Count vowels
    static void countVowels(char []ch)
    {   
        System.out.println("=========Count vowels=========");
        int count =0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]=='A' || ch[i]=='E' || ch[i]=='I' ||ch[i]=='O' || ch[i]=='U'|| ch[i]=='a' || ch[i]=='e' || ch[i]=='i' ||ch[i]=='o' || ch[i]=='u')
            {
                System.out.println(ch[i]);
                count++;
            }
        }
        System.out.println("VowelCount "+count);
    }
    
    //#2 ForString
    static void countVowelsInString()
    {   
        System.out.println("=========Count vowels ON String=========");
        String name = "Pradeep";

        int count =0;
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)=='A' || name.charAt(i)=='E' || name.charAt(i)=='I' ||name.charAt(i)=='O' || name.charAt(i)=='U'|| name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' ||name.charAt(i)=='o' || name.charAt(i)=='u')
            {
                count++;
            }
        }
        System.out.println(name);
        System.out.println("VowelCount "+count);
    }
    
    //#3Home Work
    
    //#4 Count uppercase
    static void countUpperCase(char []ch)
    {   
        System.out.println("=========Count Uppercase =========");
        int count =0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]>='A' && ch[i]<='Z')
            {
                System.out.print(ch[i]);
                count++;
            }
        }
        System.out.println();
        System.out.println("Uppercase count "+count);
    }
    


    //On string 
    static void countUpperCaseOnString()
    {   
        System.out.println("=========Count Uppercase=========");
        String name = "Pradeep";

        int count =0;
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)>='A' && name.charAt(i)<='Z' )
            {
                count++;
            }
        }
        System.out.println(name);
        System.out.println("Uppercase count: "+count);
    }
    
    //#5 count digit in a given string
    static void countDigit(char []ch)
    {   
        System.out.println("=========Count Digit =========");
        int count =0;
        for(int i=0;i<ch.length;i++)
        {
            System.out.print(ch[i]+"");
            if(ch[i]>=49 && ch[i]<=57)
            {
                
                count++;
            }
        }
        System.out.println();
        System.out.println("Count digits "+count);
    }

     static void countDigitsOnString()
    {   
        System.out.println("=========Count Uppercase=========");
        String name = "Pradeep123";

        int count =0;
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)>='0' && name.charAt(i)<='9' )
            {
                count++;
            }
        }
        System.out.println(name);
        System.out.println("Digit  count: "+count);
    }

    //#6 count special characters
     static void countSpecialCharacters()
    {   
        char ch[]={'P',' ','A','%','2','E','*'};

        System.out.println("=========Count Special characters =========");
        int count =0;
        for(int i=0;i<ch.length;i++)
        {
            System.out.print(ch[i]+"");
            if(!(ch[i]>=49 && ch[i]<=57 || ch[i]>='A' && ch[i]<='Z' || ch[i]>='a' && ch[i]<='z'))
            {
                
                count++;
            }
        }
        System.out.println();
        System.out.println("Count digits "+count);
    }

    static void countSpecialCharactersOnString()
    {   
        System.out.println("=========Count SPecialcharacters=========");
        String name = "Pradeep123@%& ";

        int count =0;
        for(int i=0;i<name.length();i++)
        {
            if(!(name.charAt(i)>=49 && name.charAt(i)<=57 || name.charAt(i)>='A' && name.charAt(i)<='Z' || name.charAt(i)>='a' && name.charAt(i)<='z') )
            {
                count++;
            }
        }
        System.out.println(name);
        System.out.println("Count special characters : "+count);
    }


    //# Search a character in a string
    static boolean isCharacterIsPresent()
    {
        System.out.println("=======Search a character===========");
        boolean found = false;
        String name = "PradeepO";
        char key ='o';
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)==key)
            {
                found=true;
                break;
            }
            else{
                found=false;
            }
        }
        System.out.println(name);
        return found;
    }

    // Count occurance
    static void coutnOccurance()
    {
        System.out.println("=======Count occurance===========");
       
        String name = "Pradeepo";
        int count =0;
        char key ='o';
        for(int i=0;i<name.length();i++)
        {
            if(name.charAt(i)==key)
            {
                count++;
            }
            
        }
        System.out.println(name);
        System.out.println("Count :"+count);
    }
    public static void main(String[] args) {

        
        
        demo1();

        demo2();
        demo3();
        lowerCase();
        System.out.println();
        charArrayDemo();
        System.out.println();
        charArrayDemo1();
        System.out.println();
        demo4();
        System.out.println();
        partialIntiilization();
        System.out.println();
        stringDemo();
        printEvenIndices();
        char temp[]={'P','R','A','D','E','E','P'};
        countVowels(temp);
        countVowelsInString();
        
        countUpperCase(temp);
        countUpperCaseOnString();
        char temp1[]={'P','1','A','D','2','E','P'};
        countDigit(temp1);

        countDigitsOnString();

        countSpecialCharacters();

        countSpecialCharactersOnString();
        if(isCharacterIsPresent())
        {
            System.out.println("Present");
        }
        else
        {

            System.out.println("Present");
        }

        coutnOccurance();

    }
}
