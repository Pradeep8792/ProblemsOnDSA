package DoubleEndedQueue;

public class Driver {
    public static void main(String[] args) {
        
        DEqueueArray queue = new DEqueueArray(5);
        System.out.println("Insert rare ");
        queue.insertFromRare(10);
        queue.insertFromRare(20);
        queue.insertFromRare(30);
        queue.insertFromRare(40);

        queue.display();

        System.out.println();

        queue.insertFront(5);
        queue.insertFront(6);
        queue.insertFront(7);

        queue.display();
        System.out.println();

        System.out.println("Delete from front "+queue.deleteFromFront());
        queue.display();

        System.out.println("Delete from front "+queue.deleteFromFront());
        queue.display();

        System.out.println("Delete from front "+queue.deleteFromFront());
        queue.display();

        System.out.println();

        System.out.println("Delete from rare "+queue.deletion());
        queue.display();

        System.out.println("Delete from rare "+queue.deletion());
        queue.display();
        
        System.out.println("Delete from rare "+queue.deletion());
        queue.display();

        System.out.println("Inser rare ");
        queue.insertFromRare(10);
        queue.insertFromRare(200);
        queue.display();
        



    }

}
