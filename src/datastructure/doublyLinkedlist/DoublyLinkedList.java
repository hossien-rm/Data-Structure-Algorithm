package datastructure.doublyLinkedlist;

public class DoublyLinkedList {

    public static class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
        }

    }

    private Node head;
    private Node tail;
    private int length;

    public DoublyLinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public void printList() {
        Node temp = head;
        System.out.print("[ ");
        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }
        System.out.println("]");
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (length > 0) {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } else {
            tail = newNode;
            head = newNode;
        }
        length++;
    }

    public void removeLast() {
        Node temp = tail;
        if (length == 0) {
            System.out.println("Your double linked list is empty");
        }
        if (length == 1) {
            tail = null;
            head = null;
        } else {
            tail = tail.prev;
            temp.prev = null;
            tail.next = null;
        }
        length--;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        length++;
    }

    public Node removeFirst() {
        Node temp = head;
        if (length == 0) {
            return null;
        } else if (length == 1) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
            temp.next = null;
        }
        length--;
        return temp;
    }

    public Node get(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        Node temp = head;
        if (index < length / 2) {
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
        } else {
            temp = tail;
            for (int i = length - 1; i > index; i--) {
                temp = temp.prev;
            }
        }
        return temp;
    }

    public boolean set(int index, int value) {
        Node temp = get(index);
        if (temp != null) {
            temp.value = value;
            return true;
        }
        return false;
    }

    public boolean insert(int index, int value) {
        if (index < 0 || index > length) {
            return false;
        } else if (index == 0) {
            prepend(value);
            return true;
        } else if (index == length) {
            append(value);
            return true;
        } else {
            Node newNode = new Node(value);
            Node before = get(index - 1);
            // don't write  [Node after = get(index)]  because we consider big O .
            Node after = before.next;
            newNode.prev = before;
            newNode.next = after;
            before.next = newNode;
            after.prev = newNode;
        }
        length++;
        return true;
    }

    public void remove(int index) {
        if (index < 0 || index >= length) {
            System.out.println("Your index is out of the range!!");
        } else if (index == 0) {
            removeFirst();
        } else if (index == (length - 1)) {
            removeLast();
        } else {
            ///approach one use three variable
            Node temp = get(index);
            /*Node before=temp.prev;
            Node after=temp.next;
            temp.next=null;
            temp.prev=null;
            before.next=after;
            after.prev=before;*/
            ///approach two use one variable
            temp.next.prev = temp.prev;
            temp.prev.next = temp.next;
            temp.next = null;
            temp.prev = null;
        }
        length--;
    }

    public int getHead() {
        return head.value;
    }

    public int getTail() {
        return tail.value;
    }

    public int getLength() {
        return length;
    }
}
