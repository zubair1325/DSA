public class DoublyLinkedLists {
    public static void doPrint() {
        if (head == null) {
            System.out.println("Linked list is empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
    }

    public static void doPrintReverse() {
        if (head == null) {
            System.out.println("Linked list is empty!");
            return;
        }
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.pre;
        }
    }

    public static class Node {
        Node next = null;
        Node pre = null;
        int data;

        Node(int data) {
            this.data = data;
        }

    }

    static Node head;
    static Node tail;

    public static void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.pre = tail;
        tail.next = newNode;
        tail = newNode;

    }

    public static void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.pre = newNode;
        head = newNode;
    }

    public static void removeFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
        head.pre = null;
    }

    public static void removeLast() {
        if (head == null) {
            return;
        }
        tail = tail.pre;
        tail.next = null;
    }

    public static void reverse() {
        Node curr = head;
        tail = head;
        Node previous = null;
        Node future;

        while (curr != null) {
            future = curr.next;
            curr.next = previous;
            curr.pre = future;
            previous = curr;
            curr = future;
        }
        head = previous;

    }

    public static void main(String[] args) {
        addFirst(5);
        addFirst(4);
        addFirst(3);
        addFirst(2);
        addFirst(1);
        removeFirst();
        removeLast();
        reverse();
        doPrint();
        System.err.println();
        doPrintReverse();
    }
}
