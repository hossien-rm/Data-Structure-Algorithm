package datastructure.stack;

public class MyQueue {

    private final ImplementStackByArrayList stack1;
    private final ImplementStackByArrayList stack2;


    public MyQueue(){
        stack1=new ImplementStackByArrayList();
        stack2=new ImplementStackByArrayList();
    }

    public void enqueueWithStack(int value){
        while (!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        stack1.push(value);
        while (!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
    }

}

