import java.util.ArrayList;

public class BasicStack {
    static ArrayList<Integer> stack = new ArrayList<>();

    public static boolean isEmpty() {
        return stack.size() == 0;
    }

    public static void doPrint() {
        while (!isEmpty()) {
            System.out.print(pop() + " ");
        }
        System.out.println();
    }

    public static void push(int data) {
        stack.add(data);
    }

    public static int peak() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return stack.getLast();
    }

    public static int pop() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }
        int data = stack.removeLast();
        return data;
    }

    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);
        push(4);
        push(5);
        doPrint();


    }
}
