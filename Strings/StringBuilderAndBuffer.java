package Strings;
public class StringBuilderAndBuffer {
    public static void Append()
    {
        StringBuilder str =new StringBuilder("java");
        str.append("programming");
        System.out.println(str);
    }
    public static void insert()
    {
        StringBuilder str =new StringBuilder("java");
        str.insert(3, "rr");
        System.out.println(str);
    }
    public static void delete()
    {
        StringBuilder str =new StringBuilder("java programming");
        str.delete(5, 9);
        System.out.println(str);
    }

    public static void replace()
    {
        StringBuilder str =new StringBuilder("java programming");
        str.replace(0, 5, "python");
        System.out.println(str);
    }

    public static void reverse()
    {
        StringBuilder str =new StringBuilder("java");
        str.reverse();
        System.out.println(str);
    }
    
    public static void capacity()
    {
        StringBuilder str =new StringBuilder("java");
        
        System.out.println(str.capacity());
    }
    //ensure capacity -- hw
    public static void setChatAt()
    {
        StringBuilder str =new StringBuilder("java");
        
       str.setCharAt(0, 'k');
       System.out.println(str);
    }

    public static void setLength()
    {
        StringBuilder str =new StringBuilder("java");
        
        str.setLength(2);
        System.out.println(str);
    }
   
    //subString
    public static void SubString()
    {
        StringBuilder str =new StringBuilder("java programming");
        
        str.substring(3, 9);
        System.out.println(str);
    } 

    //twoString
    //stringBuffer
     //therad safe


     public static void Append1()
    {
        StringBuffer str =new StringBuffer("java");
        str.append("programming");
        System.out.println(str);
    }
    public static void insert1()
    {
        StringBuffer str =new StringBuffer("java");
        str.insert(3, "rr");
        System.out.println(str);
    }
    public static void delete1()
    {
        StringBuffer str =new StringBuffer("java programming");
        str.delete(5, 9);
        System.out.println(str);
    }

    public static void replace1()
    {
        StringBuffer str =new StringBuffer("java programming");
        str.replace(0, 5, "python");
        System.out.println(str);
    }

    public static void reverse1()
    {
        StringBuffer str =new StringBuffer("java");
        str.reverse();
        System.out.println(str);
    }
    
    public static void capacity1 ()
    {
        StringBuffer str =new StringBuffer("java");
        
        System.out.println(str.capacity());
    }
    //ensure capacity -- hw
    public static void setChatAt1()
    {
        StringBuffer str =new StringBuffer("java");
        
       str.setCharAt(0, 'k');
       System.out.println(str);
    }

    public static void setLength1()
    {
        StringBuffer str =new StringBuffer("java");
        
        str.setLength(2);
        System.out.println(str);
    }
   
    //subString
    public static void SubString1()
    {
        StringBuffer str =new StringBuffer("java programming");
        
        str.substring(3, 9);
        System.out.println(str);
    } 

    //implement other methods here
    public static void main(String[] args) {
       Append();
       delete();
       replace();
       reverse();
       capacity();
       setChatAt();
       setLength();
         SubString();

         //String Buffer

          Append1();
       delete1();
       replace1();
       reverse1();
       capacity1();
       setChatAt1();
       setLength1();
         SubString1();

    }
}
