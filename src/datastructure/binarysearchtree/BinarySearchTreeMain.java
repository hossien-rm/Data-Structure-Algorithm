package datastructure.binarysearchtree;

public class BinarySearchTreeMain {

    public static void main(String[] args) {

        BinarySearchTree myBTS=new BinarySearchTree();
        System.out.println("root = "+myBTS.root);

        myBTS.insert(47);
        myBTS.insert(21);
        myBTS.insert(76);
        myBTS.insert(18);
        myBTS.insert(52);
        myBTS.insert(82);

        myBTS.insert(27);
        System.out.println(myBTS.root.left.right.value);

        System.out.println(myBTS.contains(52));

    }
}
