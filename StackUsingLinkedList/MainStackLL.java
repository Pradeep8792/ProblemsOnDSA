package StackUsingLinkedList;

public class MainStackLL {
    public static void main(String[] args) {
        
        StackLinkedList stack = new StackLinkedList();
        System.out.println("-----------");
        System.out.println("-------Initially-------");
        System.out.println("-----------");

        stack.display();
        System.out.println();

        System.out.println("Is Empty "+stack.isEmpty());

        System.out.println();
        System.out.println("-----------");
        System.out.println("-------Push ------");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);
        System.out.println();
        stack.display();
          System.out.println();
        
        System.out.println("-----------");
        System.out.println("-------Peek top element ------");
        System.out.println("Peek element "+stack.peek());
        

        System.out.println("-----------");
        System.out.println("-------Peek by postion ------");
        System.out.println("Position 1 :"+stack.peek(1));
        System.out.println("Position 2 :"+stack.peek(2));
        System.out.println("Position 3 :"+stack.peek(3));
        System.out.println("Position 4 :"+stack.peek(4));
        System.out.println("Position 5 :"+stack.peek(5));
        System.out.println("Position 6 :"+stack.peek(6));
        System.out.println("Position 7 :"+stack.peek(7));
        System.out.println();

        System.out.println("-----------");
        System.out.println("-------Pop ------");
        System.out.println("Poped element "+stack.pop());
        System.out.println("Poped element "+stack.pop());
     

        System.out.println();
        stack.display();
          System.out.println();

        System.out.println("-----------");
        System.out.println("-------TOp after pop ------");
        System.out.println("Top element "+stack.peek());
          System.out.println();

        System.out.println("-----------");
        System.out.println("-------Pop  all element ------");
        System.out.println("Poped element "+stack.pop());
        System.out.println("Poped element "+stack.pop());
        System.out.println("Poped element "+stack.pop());
        System.out.println("Poped element "+stack.pop());
        System.out.println("Poped element "+stack.pop());
        System.out.println();

        stack.display();

          System.out.println();

        System.out.println("IS empty :"+stack.isEmpty());

          System.out.println();
        System.out.println("Pop"+stack.pop());

        System.out.println();
        System.out.println(stack.peek());

    }
    
}
