package datastructure.stack;

public class Stack {

    private Node top;
    private int height;

    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public Stack(int value) {
        top = new Node(value);
        height = 1;
    }

    public void printStack() {
        Node temp = top;
        System.out.print("[ ");
        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println("]");
    }

    public boolean isEmpty(){
        if( top == null)
            return true;
        return false;
    }

    public void push(int value) {
        Node newNode = new Node(value);
        if (height == 0) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
        height++;
    }

    public Node pop() {
        if (height == 0) return null;

        Node temp = top;
        top = top.next;
        temp.next = null;

        height--;
        ///LIFO
        System.out.println("remove at first element(LIFO): " + temp.value);
        return temp;
    }

    public int getTop() {
        return top.value;
    }

    public int getHeight() {
        return height;
    }
}
