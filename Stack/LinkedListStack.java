public class LinkedListStack {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    static Node head, tail;

    private static boolean isEmpty() {
        if (head == null) {
            return true;
        }
        return false;
    }

    private static void doPrint() {
        while (!isEmpty()) {
            System.out.print(peek() + " ");
            pop();
        }
    }

    private static void push(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    private static int peek() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return head.data;
    }

    private static int pop() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }
        int data = head.data;
        head = head.next;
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
