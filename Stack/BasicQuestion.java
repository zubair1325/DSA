import java.util.*;

public class BasicQuestion {
    static Stack<Integer> stack = new Stack<>();

    public static void pushBottom(int data) {
        if (stack.isEmpty()) {
            stack.push(data);
            return;
        }
        int value = stack.pop();
        pushBottom(data);
        stack.push(value);
    }

    public static String reverseString(String str) {
        Stack<Character> ch = new Stack<>();
        int i = 0;
        while (i < str.length()) {
            ch.push(str.charAt(i));
            i++;
        }
        StringBuilder sb = new StringBuilder();
        while (!ch.isEmpty()) {
            sb.append(ch.pop());
        }
        return sb.toString();

    }

    public static void reverseStack() {
        if (stack.isEmpty()) {
            return;
        }
        int data = stack.pop();
        reverseStack();
        pushBottom(data);
    }

    public static void stockSpan(int stock[], int span[]) {
        span[0] = 1;
        stack.push(0);
        for (int i = 1; i < stock.length; i++) {
            int current = stock[i];
            while (!stack.isEmpty() && current >= stock[stack.peek()]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - stack.peek();
            }
            stack.push(i);
        }

    }

    public static void nextGreaterElement(int arr[], int nextGreater[]) {
        nextGreater[arr.length - 1] = -1;
        stack.push(arr.length - 1);

        for (int i = arr.length - 2; i >= 0; i--) {
            int current = arr[i];
            while (!stack.isEmpty() && current > arr[stack.peek()]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                nextGreater[i] = -1;
                stack.push(i);
            } else {
                nextGreater[i] = arr[stack.peek()];
            }
            stack.push(i);
        }
    }

    public static boolean validParentheses(String str) {// {}()[]
        Stack<Character> ch = new Stack<>();
        int i = 0;
        while (i < str.length()) {
            char c = str.charAt(i);
            if (c == ')' || c == '}' || c == ']') {
                if (c == ')' && ch.peek() == '(') {
                    ch.pop();
                } else if (c == ']' && ch.peek() == '[') {
                    ch.pop();
                } else if (c == '}' && ch.peek() == '{') {
                    ch.pop();
                } else {
                    return false;
                }
            } else {
                ch.push(c);
            }
            i++;

        }
        return ch.isEmpty();
    }

    public static boolean findDuplicateParentheses(String str) {
        Stack<Character> ch = new Stack<>();
        int i = 0;

        while (i < str.length()) {
            char current = str.charAt(i);
            if (current == ')') {
                int count = 0;
                while (ch.peek() != '(') {//(a+b)
                    count++;
                    ch.pop();
                    System.out.println(count);
                }
                if (count < 1) {
                    System.out.println(ch.peek());
                    return true;
                } else {
                    ch.pop();
                }
            } else {
                ch.push(current);
            }
            i++;

        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicateParentheses("(a+b)"));
    }
}
