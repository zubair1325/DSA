public class LinkedListBasic {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    static int size = 0;

    public static void doPrint(Node head) {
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

    public static void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public static void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public static void addAnyIndex(int index, int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        if (index == 1) {
            size--;
            addFirst(data);
            return;
        }
        Node temp = head;
        while (temp != null && index - 1 > 1) {
            temp = temp.next;
            index--;
        }
        if (temp == null) {
            System.out.println("enter valid index");
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;

    }

    public static int removeFirst() {
        if (head == null) {
            System.out.println("empty");
            return Integer.MIN_VALUE;
        }
        if (size == 1) {
            int data = head.data;
            head = tail = null;
            size--;
            return data;
        }
        size--;
        int data = head.data;
        head = head.next;
        return data;

    }

    public static int removeLast() {
        if (head == null) {
            System.out.println("empty");
            return Integer.MIN_VALUE;
        }
        Node temp = head;
        int data = tail.data;

        if (size == 1) {
            head = tail = null;
            size--;
            return data;
        }
        size--;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        return data;

    }

    public static int removeAnyIndex(int index) {
        if (size == 0) {
            return -1;
        }
        if (index == 1) {
            return removeFirst();
        }
        Node temp = head;
        while (temp != null && index - 1 > 1) {
            temp = temp.next;
            index--;
        }
        if (temp == null) {
            System.out.println("enter valid index");
            return -1;
        }
        int data = temp.next.data;
        temp.next = temp.next.next;
        size--;
        return data;
    }

    public static int findKey(int key) {
        if (head == null) {
            return -1;
        }
        int index = 1;
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return index;
            }
            temp = temp.next;
            index++;
        }
        return -1;
    }

    public static int findKeyRecursive(int key, Node temp, int index) {
        if (temp == null) {
            return -1;
        }
        if (temp.data == key) {
            return index;
        }
        return findKeyRecursive(key, temp.next, index + 1);
    }

    public static Node reverseLinkedList() {
        if (head == null) {
            return null;
        }
        Node current = tail = head;
        Node pre = null;
        Node future;

        while (current != null) {
            future = current.next;
            current.next = pre;
            pre = current;
            current = future;

        }
        head = pre;
        return head;

    }

    public static int removeAnyFromLast(int index) {
        if (head == null) {
            return -1;
        }
        if (size == index) {
            return removeFirst();
        }
        Node temp = head;
        int i = 1;
        while (size - index > i) {
            temp = temp.next;
            i++;
        }
        if (temp == null) {
            System.out.println("null");
            return -1;
        }
        int data = temp.next.data;
        temp.next = temp.next.next;
        size--;
        return data;
    }

    public static Node findMidNode(Node head) {
        if (head == null) {
            return null;
        }
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node reverse(Node curr) {
        Node pre = null;
        Node future;
        while (curr != null) {
            future = curr.next;
            curr.next = pre;
            pre = curr;
            curr = future;
        }
        return pre;
    }

    public static boolean isPalindrome() {
        Node left = head;
        Node temp = findMidNode(head);
        Node right = reverse(temp.next);
        temp.next = null;
        doPrint(left);
        System.out.println();
        doPrint(right);
        while (left != null && right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;

    }

    public static Node detectLoop() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                System.out.println("loop present");
                return fast;
            }

        }
        return null;
    }

    public static void removeCycle() {
        Node slow = head;
        Node fast = detectLoop();
        Node pre = null;
        while (slow != fast) {
            pre = fast;
            slow = slow.next;
            fast = fast.next;
        }
        pre.next = null;
    }

    public static Node margeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node midNode = findMidNode(head);
        Node right = midNode.next;
        midNode.next = null;
        Node l = margeSort(head);
        Node r = margeSort(right);
        return doSort(l, r);
    }

    public static Node doSort(Node left, Node right) {
        Node pre = new Node(-1);
        Node temp = pre;

        while (left != null && right != null) {
            if (left.data < right.data) {
                temp.next = left;
                left = left.next;
            } else {
                temp.next = right;
                right = right.next;
            }
            temp = temp.next;
        }
        while (left != null) {
            temp.next = left;
            left = left.next;
            temp = temp.next;
        }
        while (right != null) {
            temp.next = right;
            right = right.next;
            temp = temp.next;
        }
        return pre.next;
    }

    public static void zigZag() {
        Node mid = findMidNode(head);
        Node left = head;
        Node right = reverse(mid.next);
        mid.next = null;

        Node nextL, nextR;
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;

            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }

    }

    public static void main(String[] args) {
        addFirst(6);
        addFirst(12);
        addFirst(8);
        addFirst(14);
        addFirst(5);
        addFirst(5);
        doPrint(head);
        System.out.println();
        zigZag();
        doPrint(head);

    }
}
