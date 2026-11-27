package Stackop;

public class MainStack {
    public static void main(String[] args) {
        StackOperations obj = new StackOperations(5);
        obj.push(10);
        obj.push(20);
        obj.push(30);
        obj.push(40);

        obj.display();
        
        obj.pop();
        obj.display();

    }
}
