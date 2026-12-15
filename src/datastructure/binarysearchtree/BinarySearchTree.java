package datastructure.binarysearchtree;

public class BinarySearchTree {

    Node root;

    public static class Node {
        public int value;
        /**
         * put less than node of root
         */
        public Node left;
        /**
         * put greater than node of root
         */
        public Node right;

        public Node(int value) {
            this.value = value;
        }
    }

    public boolean insert(int value) {
        Node newNode = new Node(value);
        if (root == null) {
            root = newNode;
            return true;
        }
        Node temp = root;
        while (true) {
            if (newNode.value == temp.value) return false;
            if (newNode.value < temp.value) {
                if (temp.left == null) {
                    temp.left = newNode;
                    return true;
                }
                temp = temp.left;
            } else {
                if (temp.right == null) {
                    temp.right = newNode;
                    return true;
                }
                temp = temp.right;

            }
        }
    }

    public boolean contains(int value) {
        Node temp = root;
        /*while (temp != null) {
            if (value< temp.value) {
                if (temp.left == null) return false;
                if (temp.left.value == value) {
                    return true;
                }
                temp = temp.left;
            } else {
                if (temp.right == null) return false;
                if (temp.right.value == value) {
                    return true;
                }
                temp = temp.right;
            }
        }*/
        /**
         * Approach Two
         * */
        while (temp != null) {
            if (value < temp.value) {
                temp = temp.left;
            } else if (value > temp.value) {
                temp = temp.right;
            } else {
                return true;
            }
        }
        return false;
    }


}
