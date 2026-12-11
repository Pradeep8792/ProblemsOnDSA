package QueueUsingLinkedList;

public class MainQueueLinkedList {
    public static void main(String[] args) {
        
        QueueLinkedList queue = new QueueLinkedList();
        
        System.out.println("-------------------");
        System.out.println("--------Initally-----");
        System.out.println("-------------------");

        queue.isEmpty();
        System.out.println();

        System.out.println("is Empty "+ queue.isEmpty());

        System.out.println("-------------------");
        System.out.println("--------Enqueue-----");
        System.out.println("-------------------");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();
        System.out.println();

        System.out.println("Front element "+queue.peek());

        System.out.println();

        System.out.println("-------------------");
        System.out.println("--------Deuque-----");
        System.out.println("-------------------");

        System.out.println("Dequeue "+queue.dequeue());
        System.out.println();
        queue.display();
        System.out.println();

        System.out.println("-------------");

        System.out.println("Dequeue "+queue.dequeue());
        System.out.println("Dequeue "+queue.dequeue());
        System.out.println("Dequeue "+queue.dequeue());
        System.out.println("Dequeue "+queue.dequeue());

        System.out.println();

        queue.display();
        System.out.println();

        System.out.println("IS empty "+queue.isEmpty());

        System.out.println();
        System.err.println("Try one more deque ");
        System.out.println("Dequeue "+queue.dequeue());

        System.out.println();

        System.out.println("Try peek "+queue.peek());

        queue.display();


    }
    
   
    
}
