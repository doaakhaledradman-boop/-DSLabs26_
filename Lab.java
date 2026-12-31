package assignment_1;

import java.util.Arrays;

// Q1: Clone an array
class Q1 {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int[] clone = arr.clone();
        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Clone: " + Arrays.toString(clone));
    }
}

// Q3: Remove a specific element from an array
class Q3 {
    static int[] removeElement(int[] arr, int val) {
        int idx = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == val) {
                idx = i;
                break;
            }
        }
        if (idx == -1) return arr;

        int[] res = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i == idx) continue;
            res[j++] = arr[i];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        arr = removeElement(arr, 3);
        System.out.println(Arrays.toString(arr));
    }
}

// Node for Singly Linked List (Q5, Q7, Q9)
class Node {
    int data;
    Node next;
    Node(int d) { data = d; next = null; }
}

// Q5: Concatenate two linked lists
class Q5 {
    static Node concat(Node h1, Node h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        Node t = h1;
        while (t.next != null) t = t.next;
        t.next = h2;
        return h1;
    }
}

// Q7: Search element in singly linked list and return position
class Q7 {
    static int search(Node head, int target) {
        int pos = 1;
        Node cur = head;
        while (cur != null) {
            if (cur.data == target) return pos;
            cur = cur.next;
            pos++;
        }
        return -1;
    }
}

// Q9: Remove from specific position in singly linked list
class Q9 {
    static Node removeAt(Node head, int pos) {
        if (head == null || pos < 1) return head;
        if (pos == 1) return head.next;

        Node cur = head;
        for (int i = 1; i < pos - 1 && cur != null; i++) {
            cur = cur.next;
        }
        if (cur == null || cur.next == null) return head;

        cur.next = cur.next.next;
        return head;
    }
}

// Node for Doubly Linked List (Q11)
class DNode {
    int data;
    DNode next, prev;
    DNode(int d) { data = d; next = null; prev = null; }
}

// Q11: Traverse doubly linked list in reverse and print
class Q11 {
    static void printReverse(DNode tail) {
        DNode cur = tail;
        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.prev;
        }
        System.out.println();
    }
}

// Node for Circular Linked List (Q13, Q15)
class CNode {
    int data;
    CNode next;
    CNode(int d) { data = d; next = null; }
}

// Q13: Insert node at specific position in circular linked list
class Q13 {
    static CNode insert(CNode head, int data, int pos) {
        CNode node = new CNode(data);

        if (head == null) {
            node.next = node;
            return node;
        }

        if (pos == 1) {
            CNode t = head;
            while (t.next != head) t = t.next;
            t.next = node;
            node.next = head;
            return node;
        }

        CNode cur = head;
        for (int i = 1; i < pos - 1 && cur.next != head; i++) {
            cur = cur.next;
        }
        node.next = cur.next;
        cur.next = node;
        return head;
    }
}

// Q15: Search element in circular linked list
class Q15 {
    static boolean search(CNode head, int target) {
        if (head == null) return false;

        CNode cur = head;
        do {
            if (cur.data == target) return true;
            cur = cur.next;
        } while (cur != head);

        return false;
    }
}

// Main class (public class Lab)
public class Lab {
    public static void main(String[] args) {
        Q1.main(args);
        Q3.main(args);

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        a.next = b;
        b.next = c;

        Node d = new Node(4);
        Node e = new Node(5);
        d.next = e;

        Node head = Q5.concat(a, d);
        System.out.println("Q7: " + Q7.search(head, 2));
        head = Q9.removeAt(head, 2);
        System.out.println("Q9: " + head.data);

        DNode d1 = new DNode(10);
        DNode d2 = new DNode(20);
        DNode d3 = new DNode(30);
        d1.next = d2; d2.prev = d1;
        d2.next = d3; d3.prev = d2;
        Q11.printReverse(d3);

        CNode c1 = new CNode(100);
        c1.next = c1;
        CNode cHead = Q13.insert(c1, 200, 2);
        System.out.println("Q15: " + Q15.search(cHead, 200));
    }
}