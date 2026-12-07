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

    public boolean isPalindrome() {
        if (length <= 1) return true;

        Node forward = head;
        Node backward = tail;
        for (int i = 0; i < length / 2; i++) {
            if (forward.value != backward.value) return false;
            forward = forward.next;
            backward = backward.prev;
        }
        return true;
    }

    public void reverse() {
        Node current = head;
        Node temp = null;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        temp = head;
        head = tail;
        tail = temp;
    }

    public void partitionList(int x) {
        Node d1 = new Node(0);
        Node d2 = new Node(0);
        Node prev1 = d1;
        Node prev2 = d2;
        Node current = head;
        while (current != null) {
            if (current.value < x) {
                prev1.next = current;
                current.prev = prev1;
                prev1 = current;
            } else {
                prev2.next = current;
                current.prev = prev2;
                prev2 = current;
            }
            current = current.next;
        }

        prev2.next = null;
        prev1.next = d2.next;
        if (d2.next != null) {
            d2.next.prev = prev1;
        }
        head = d1.next;
        if (head != null) {
            head.prev = null;
        }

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
