import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class Question3 {

    static Node head, tail;

    static void insertAtEnd(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    static void insertAfterPosition(int value, int position) {
        Node current = head;

        for (int i = 0; i < position; i++) {
            current = current.next;
        }

        Node newNode = new Node(value);
        newNode.prev = current;
        newNode.next = current.next;

        if (current.next != null) {
            current.next.prev = newNode;
        } else {
            tail = newNode;
        }

        current.next = newNode;
    }

    static void printForward() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    static void printBackward() {
        Node current = tail;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            insertAtEnd(sc.nextInt());
        }

        int x = sc.nextInt();
        int p = sc.nextInt();

        insertAfterPosition(x, p);

        printForward();
        printBackward();

        sc.close();
    }
}
