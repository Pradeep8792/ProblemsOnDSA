package Generics;

public class MainQueue {
    public static void main(String[] args) {
        QueueUsingArrayList queue = new QueueUsingArrayList(10);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.display();
        System.out.println();

        queue.dequeue();
        queue.dequeue();
        System.out.println("Display");
        queue.display();

        queue.enqueue(50);
        queue.display();


    }
}
