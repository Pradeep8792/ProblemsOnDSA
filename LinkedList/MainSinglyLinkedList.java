package LinkedList;

public class MainSinglyLinkedList {
    public static void main(String[] args) {
        
        SinglyLinkedList sorted1 = new SinglyLinkedList();
        sorted1.insertAtStart(55);
        sorted1.insertAtStart(45);
        sorted1.insertAtStart(35);
        sorted1.insertAtStart(25);
        sorted1.insertAtStart(15);
        sorted1.insertAtStart(5);
        sorted1.printAllNodes();
        
        SinglyLinkedList sorted2 = new SinglyLinkedList();
        sorted2.insertAtStart(30);
        sorted2.insertAtStart(20);
        sorted2.insertAtStart(10);
        sorted2.printAllNodes();

        SinglyLinkedList mergeList= SinglyLinkedList.mergeLists(sorted1, sorted2);
        mergeList.printAllNodes();
        
        
    }
    
    public void test1()
    {
        
                SinglyLinkedList obj = new SinglyLinkedList();
                SinglyLinkedList singelLinked = new SinglyLinkedList();
                SinglyLinkedList singelList = new SinglyLinkedList();
               
                //  obj.printAllNodes();
                // obj.insertAtStart(10);
                //  obj.printAllNodes();
                // obj.insertAtStart(20);
                //  obj.printAllNodes();
                // obj.insertAtStart(30);
                //  obj.printAllNodes();
                // obj.insertAtStart(40);
                //  obj.printAllNodes();
                // obj.insertAtStart(50);
                // obj.printAllNodes();
        
                // singelLinked.insertAtEnd(101);
                // singelLinked.printAllNodes();
             
                // singelLinked.insertAtAnyPosition(200, 2);
                // singelLinked.printAllNodes();
                
                // obj.printAllNodes();
                // obj.insertAtAnyPosition(500, 0);
                // obj.printAllNodes();
                // obj.insertAtAnyPosition(500, 1);
                // obj.printAllNodes();
                // obj.insertAtAnyPosition(111, 6);
                // obj.printAllNodes();
        
                // singelList.insertAtAnyPosition(111, 1);
                // singelList.printAllNodes();
                // singelList.insertAtAnyPosition(222, 1);
                // singelList.printAllNodes();
        
                // singelList.findKey(0);
                // singelList.findKey(111);
                //  singelList.printAllNodes();
                 
                //  singelList.skipTheNumbers();
                //  singelList.insertAtEnd(101);
                //  singelList.insertAtEnd(102);
                //  singelList.insertAtEnd(103);
                //  singelList.insertAtEnd(104);
                //  singelList.insertAtEnd(105);
                //  singelList.insertAtEnd(106);
                // singelList.insertAtEnd(107);
                //  singelList.printAllNodes();
                // singelList.insertAtStart(10);
                // singelList.printAllNodes();
                // singelList.deleteAtEnd();
                // singelList.deleteAtAnyPostition(2);
        
                  obj.printAllNodes();
                obj.insertAtStart(10);
                 obj.printAllNodes();
                obj.insertAtStart(20);
                 obj.printAllNodes();
                obj.insertAtStart(30);
                 obj.printAllNodes();
                obj.insertAtStart(40);
                 obj.printAllNodes();
                obj.insertAtStart(50);
                obj.printAllNodes();
        
                obj.deleteAtEnd();
                obj.printAllNodes();
                obj.deleteAtStart();
                obj.printAllNodes();
                // obj.createLoop();
                
                // System.out.println("is loop is present ? "+obj.isloopPresent());
                obj.findMiddleElement();
        
                Node firstNode= obj.getNodeAtStartAndRemoveIt();
                System.out.println("Extracted "+firstNode);

    }
    
}
