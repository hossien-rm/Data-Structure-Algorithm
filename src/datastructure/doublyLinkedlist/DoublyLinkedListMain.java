package datastructure.doublyLinkedlist;

public class DoublyLinkedListMain {
    public static void main(String[] args) {
        DoublyLinkedList myDll1=new DoublyLinkedList(2);
        System.out.println(myDll1.getHead());
        System.out.println(myDll1.getTail());
        System.out.println(myDll1.getLength());
        myDll1.append(3);
        myDll1.append(4);
        myDll1.printList();
        myDll1.removeLast();
        myDll1.printList();
        myDll1.prepend(1);
        myDll1.printList();
        myDll1.removeFirst();
        myDll1.removeFirst();
        myDll1.printList();

        DoublyLinkedList myDll2=new DoublyLinkedList(0);
        myDll2.prepend(-1);
        myDll2.prepend(-2);
        myDll2.append(1);
        myDll2.append(2);
        myDll2.printList();
        System.out.println("call index 1: "+ myDll2.get(1).value);
        System.out.println("call index 3: "+ myDll2.get(3).value);
        myDll2.set(2,100);
        myDll2.printList();
        myDll2.insert(4,99);
        myDll2.printList();
        myDll2.remove(2);
        myDll2.remove(3);
        myDll2.printList();

        DoublyLinkedList myDll3=new DoublyLinkedList(1);
        myDll3.append(2);
        myDll3.append(4);
        myDll3.append(2);
        myDll3.append(1);
        System.out.println("Is Palindrome? "+ myDll3.isPalindrome());

        myDll2.reverse();
        myDll2.printList();

        DoublyLinkedList myDll4=new DoublyLinkedList(3);
        myDll4.append(8);
        myDll4.append(5);
        myDll4.append(10);
        myDll4.append(2);
        myDll4.append(1);
        myDll4.partitionList(5);
        myDll4.printList();
    }
}
