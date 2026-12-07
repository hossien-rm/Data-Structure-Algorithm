package datastructure.stack;

import java.util.ArrayList;

public class ImplementStackByArrayList {

    private ArrayList<Object> stackArrayList = new ArrayList<>();

    public boolean isEmpty() {
        return stackArrayList.isEmpty();
    }

    public ArrayList<Object> getStackArrayList() {
        return stackArrayList;
    }

    public <T> void push(T value) {
        stackArrayList.add(value);
    }

    public Object pop() {
        if (stackArrayList.isEmpty()) return null;
        return stackArrayList.removeLast();
    }


    public void printStack() {
        System.out.print("[ ");
        for (int i = stackArrayList.size() - 1; i >= 0; i--) {
            System.out.print(stackArrayList.get(i) + " ");
        }
        System.out.println("]");
    }

    public static String reverseString(String word) {
        ImplementStackByArrayList stack = new ImplementStackByArrayList();
        String reverseString = "";
        for (char c : word.toCharArray()) {
            stack.push(c);
        }
        while (!stack.isEmpty()) {
            reverseString += stack.pop();
        }

        return reverseString;
    }
}
