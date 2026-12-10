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

    public <T> T peek() {
        if (stackArrayList.isEmpty()) {
            return null;
        } else {
            return (T) stackArrayList.getLast();
        }
    }


    public void printStack() {
        System.out.print("[ ");
        for (int i = stackArrayList.size() - 1; i >= 0; i--) {
            System.out.print(stackArrayList.get(i) + " ");
        }
        System.out.println("]");
    }

    public static boolean isBalancedParentheses(String parentheses) {
        ImplementStackByArrayList stack = new ImplementStackByArrayList();

        for (char c : parentheses.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty() || !Character.valueOf('(').equals(stack.pop())) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void sort(ImplementStackByArrayList stack) {
        ImplementStackByArrayList newStack = new ImplementStackByArrayList();
        while (!stack.isEmpty()) {
            Integer temp = (Integer) stack.pop();
            while (!newStack.isEmpty() && (Integer) newStack.peek() > temp) {
                stack.push(newStack.pop());
            }
            newStack.push(temp);
        }
        while (!newStack.isEmpty()) {
            stack.push(newStack.pop());
        }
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
