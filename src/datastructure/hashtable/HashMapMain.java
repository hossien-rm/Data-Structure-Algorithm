package datastructure.hashtable;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class HashMapMain {
    public static void main(String[] args) {

        HashTable hashTable = new HashTable();
        hashTable.set("Shayan", 100);
        hashTable.set("Yazdan", 90);
        hashTable.set("Azam", 80);
        hashTable.printTable();

        System.out.println("======================================================================");

        System.out.println(hashTable.get("Shayan"));
        System.out.println(hashTable.get("yazdan"));
        System.out.println(hashTable.get("Azam"));

        System.out.println("======================================================================");

        System.out.println(hashTable.keys());

        System.out.println("======================================================================");

        int[] array1 = {1, 3, 5};
        int[] array2 = {2, 4, 6};
        System.out.println(anyMatches1(array1, array2));

        System.out.println("======================================================================");

        int[] array3 = {1, 3, 5};
        int[] array4 = {2, 4, 6};
        System.out.println(anyMatches2(array3, array4));

        System.out.println("======================================================================");

        int[] array = {1, 2, 3, 2, 4, 1};
        System.out.println(HashTable.findDuplicate(array));

        System.out.println("======================================================================");

        System.out.println(HashTable.nonRepeatChar("success"));

        System.out.println("======================================================================");

        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(HashTable.groupAnagrams(words));

        System.out.println("======================================================================");

        int[] nums = {1, 3, 2, 2, 3};
        System.out.println(Arrays.toString(HashTable.twoSum(nums, 4)));

        System.out.println("======================================================================");

        int[] nums2 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(HashTable.rangeSum(nums2, 9)));

        System.out.println("======================================================================");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 1, 2, 5, 6, 7, 3, 4, 8, 9, 5);
        System.out.println(HashTable.removeDuplicate(numbers));

        System.out.println("======================================================================");

        String string = "success";
        System.out.println(HashTable.hasUniqueChars(string));

        System.out.println("======================================================================");

        int[] num1 = {1,2,4};
        int[] num2 = {3,4,5};
        System.out.println(HashTable.findPairs(num1,num2,6));

        System.out.println("======================================================================");

        int [] arrays={-1, -2, -3, 0, 1};
        System.out.println(HashTable.lengthLongestConsecutiveSequence(arrays));
    }

    /**
     * Not efficient way because Big O is O(n2)
     */
    public static boolean anyMatches1(int[] array1, int[] array2) {
        for (int i : array1) {
            for (int j : array2) {
                if (i == j) return true;
            }
        }
        return false;
    }

    /**
     * efficient way because Big O is O(n)
     */
    public static boolean anyMatches2(int[] array1, int[] array2) {
        HashMap<Integer, Boolean> myHashMap = new HashMap<>();
        for (int i : array1) {
            myHashMap.put(i, true);
        }

        for (int j : array2) {
            if (myHashMap.get(j) != null) return true;
        }
        return false;
    }

}
