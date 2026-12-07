package datastructure.queue;

public class Main {
    public static void main(String[] args) {

    Queue q1=new Queue(9);
        System.out.println(q1.getFirst());
        System.out.println(q1.getLast());
        System.out.println(q1.getLength());
        q1.enqueue(10);  //O(1) but remove element at end is O(n)
        q1.enqueue(11);
        q1.enqueue(12);
        q1.printQueue();
        System.out.println(q1.dequeue().value); //O(1)
        System.out.println(q1.dequeue().value);
        q1.printQueue();


    }
}
