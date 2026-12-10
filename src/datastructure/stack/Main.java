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

        System.out.println(ImplementStackByArrayList.isBalancedParentheses("(())"));

        ImplementStackByArrayList stack1=new ImplementStackByArrayList();
        stack1.push(1);
        stack1.push(3);
        stack1.push(2);
        stack1.push(4);
        stack1.printStack();
        ImplementStackByArrayList.sort(stack1);
        stack1.printStack();

        MyQueue myQueue=new MyQueue();
        myQueue.enqueueWithStack(1);
        myQueue.enqueueWithStack(2);
        myQueue.enqueueWithStack(3);
        myQueue.enqueueWithStack(4);
        System.out.println(myQueue);


    }
}
