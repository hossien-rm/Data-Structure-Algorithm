package datastructure.hashtable;

public class HashTable {

    private int size = 7;
    private Node[] bucket;

    static class Node {
        private String key;
        private int value;
        private Node next;

        public Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public HashTable() {
        bucket = new Node[size];
    }

    public void printTable() {
        for (int i = 0; i < bucket.length; i++) {
            System.out.println(i + ":");
            Node temp = bucket[i];
            while (temp != null) {
                System.out.println("  { " + temp.key + " : " + temp.value+ " }");
                temp=temp.next;
            }

        }
    }

    private int hash(String key){
        int hash=0;
        char [] chars=key.toCharArray();
        for (int asciiCode : chars) {
            hash = (hash + asciiCode * 23) % chars.length;
        }
        return hash;
    }

    public void set(String key, int value){
        int index=hash(key);
        Node newNode=new Node(key,value);
        if(bucket[index] == null){
            bucket[index]=newNode;
        }else {
            Node temp=bucket[index];
            while(temp.next != null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
}
