package Generics;

public class GenericDemo
{
    public static void main(String[] args) {
        Box<Integer> Box = new Box<Integer>(10);
        int value = Box.get();
        System.out.println(value);

        Box<String> myBox = new Box<String>("Hello");

        String name =myBox.get();
        System.out.println(name);

        Pair<Integer,String> obj = new Pair<Integer,String>(100,"Hello world");
        
        System.out.println("Value :"+obj.key);
        System.out.println("Value :"+obj.value);

        

        

    }

}