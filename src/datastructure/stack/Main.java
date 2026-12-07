package datastructure.stack;

public class Main {
    public static void main(String[] args) {

        Stack s1 = new Stack(10);
        System.out.println(s1.getTop());
        System.out.println(s1.getHeight());
        s1.push(9);
        s1.push(8);
        s1.push(7);
        s1.push(6);
        s1.printStack();
        s1.pop();
        s1.printStack();

        //LIFO
        ImplementStackByArrayList stack=new ImplementStackByArrayList();
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.printStack();
        stack.pop();
        stack.printStack();

        System.out.println(ImplementStackByArrayList.reverseString("Shayan"));


    }
}
