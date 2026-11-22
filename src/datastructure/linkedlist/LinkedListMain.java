package datastructure.linkedlist;

public class LinkedListMain {
    public static void main(String[] args) {

        LinkedList myLinkedList = new LinkedList(4);


        myLinkedList.append(7);
        myLinkedList.append(8);

        myLinkedList.prepend(3);

        myLinkedList.printList();

        System.out.println("remove first: " + myLinkedList.removeFirst().getValue());

        myLinkedList.printList();

        System.out.println("Get element of index 2: " + myLinkedList.get(2).getValue());

        myLinkedList.set(2, 0);

        myLinkedList.insert(3, 2);

        myLinkedList.remove(1);

        myLinkedList.printList();

        System.out.println("remove: " + myLinkedList.removeLast().getValue());
        System.out.println("remove: " + myLinkedList.removeLast().getValue());
        System.out.println("remove: " + myLinkedList.removeLast().getValue());
        System.out.println("remove: " + myLinkedList.removeLast());

        LinkedList myLinkedList1 = new LinkedList(1);
        myLinkedList1.append(2);
        myLinkedList1.append(3);
        myLinkedList1.append(4);
        myLinkedList1.append(5);
        myLinkedList1.append(6);

        myLinkedList1.printList();
        myLinkedList1.reverse();
        myLinkedList1.printList();

        myLinkedList1.reverse();
        System.out.println("find middle of list: " + myLinkedList1.findMiddleNode().getValue());

        System.out.println("has loop? " + myLinkedList1.hasLoop());

        LinkedList myLinkedList2 = new LinkedList(1);
        myLinkedList2.append(2);
        myLinkedList2.append(3);
        myLinkedList2.append(4);
        myLinkedList2.append(5);
        LinkedList.Node head = myLinkedList2.getHead();
        LinkedList.Node tail = myLinkedList2.getTail();
        tail.setNext(head);
        System.out.println(myLinkedList2.hasLoop());

        System.out.println("second from End : " + myLinkedList1.findKthFromEnd(2).getValue());

        myLinkedList1.prepend(1);
        myLinkedList1.printList();
        myLinkedList1.removeDuplicate();
        myLinkedList1.printList();

        LinkedList binary=new LinkedList(1);
        binary.append(0);
        binary.append(1);
        binary.append(1);
        System.out.println(binary.binaryToDecimal());

        LinkedList partition=new LinkedList(2);
        partition.append(6);
        partition.append(4);
        partition.append(1);
        partition.append(8);
        partition.printList();
        partition.partitionList(4);
        partition.printList();

        partition.swapPairs();
        partition.printList();
    }

}
