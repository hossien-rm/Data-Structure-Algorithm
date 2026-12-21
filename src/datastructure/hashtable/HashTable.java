package datastructure.hashtable;

import java.util.*;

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
                System.out.println("  { " + temp.key + " : " + temp.value + " }");
                temp = temp.next;
            }

        }
    }

    private int hash(String key) {
        int hash = 0;
        char[] chars = key.toCharArray();
        for (int asciiCode : chars) {
            hash = (hash + asciiCode * 23) % chars.length;
        }
        return hash;
    }

    public void set(String key, int value) {
        int index = hash(key);
        Node newNode = new Node(key, value);
        if (bucket[index] == null) {
            bucket[index] = newNode;
        } else {
            Node temp = bucket[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public int get(String key) {
        int index = hash(key);
        Node temp = bucket[index];
        while (temp != null) {
            if (temp.key.equals(key)) {
                return temp.value;
            } else {
                temp = temp.next;
            }
        }
        return 0;
    }

    public ArrayList<String> keys() {
        ArrayList<String> allKeys = new ArrayList<>();
        for (Node node : bucket) {
            Node temp = node;
            while (temp != null) {
                allKeys.add(temp.key);
                temp = temp.next;
            }
        }
        return allKeys;
    }

    public static ArrayList<Object> findDuplicate(int[] array) {
        ArrayList<Object> listNumber = new ArrayList<>();
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int num : array) {
            hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry entry : hashMap.entrySet()) {
            Object object = entry.getValue();
            Integer one = (Integer) object;
            if (one > 1) {
                listNumber.add(entry.getKey());
            }
        }
        return listNumber;
    }

    public static ArrayList<Object> nonRepeatChar(String string) {
        char[] chars = string.toCharArray();
        HashMap<Character, Integer> hashMap = new HashMap<>();
        ArrayList<Object> listChar = new ArrayList<>();
        for (char c : chars) {
            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry entry : hashMap.entrySet()) {
            Object object = entry.getValue();
            Integer one = (Integer) object;
            if (one == 1) {
                listChar.add(entry.getKey());
            }
        }
        return listChar;
    }

    public static Collection<ArrayList<String>> groupAnagrams(String[] words) {
        HashMap<String, ArrayList<String>> hashMap = new HashMap<>();
        for (String word : words) {
            char[] array = word.toCharArray();
            Arrays.sort(array);
            String sortWord = new String(array);
            if (hashMap.containsKey(sortWord)) {
                hashMap.get(sortWord).add(word);
            } else {
                ArrayList<String> list = new ArrayList<>();
                list.add(word);
                hashMap.put(sortWord, list);
            }
        }
        return hashMap.values();
    }

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int complement = target - num;

            if (numMap.containsKey(complement)) {
                return new int[]{numMap.get(complement), i};
            }
            numMap.put(num, i);
        }

        return new int[]{};
    }

    public static int[] rangeSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        numMap.put(0, -1);
        int currentSum = 0;
        for (int i = 0; i < nums.length; i++) {
            currentSum = currentSum + nums[i];
            int result = currentSum - target;
            if (numMap.containsKey(result)) {
                return new int[]{numMap.get(result) + 1, i};
            }
            numMap.put(currentSum, i);
        }
        return new int[]{};
    }

    public static Set<Integer> removeDuplicate(List<Integer> nums) {
        return new HashSet<>(nums);
    }

    public static boolean hasUniqueChars(String string) {
        char[] chars = string.toCharArray();
        Set<Character> mySet = new HashSet<>();
        for (char c : chars) {
            if (mySet.contains(c)) {
                return false;
            } else {
                mySet.add(c);
            }
        }
        return true;
    }

    public static List<String> findPairs(int[] array1, int[] array2, int target) {
        Set<Integer> mySet = new HashSet<>();
        List<int[]> list = new ArrayList<>();
        for (int integer : array1) {
            mySet.add(integer);
        }
        for (int i : array2) {
            int result = target - i;
            if (mySet.contains(result)) {
                list.add(new int[]{result, i});
            }
        }
        List<String> improveFormat = new ArrayList<>();
        for (int[] array : list) {
            String result = Arrays.toString(array);
            improveFormat.add(result);
        }
        return improveFormat;
    }

    public static int lengthLongestConsecutiveSequence(int[] array) {
        Set<Integer> mySet = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for (int integer : array) {
            mySet.add(integer);
        }

        for (int num : mySet) {
            int sub = num - 1;
            if (mySet.contains(sub)) {
                list.add(num);
            }
        }

        if (list.isEmpty()) {
            return 0;
        }

        return list.size()+ 1;
    }

}
