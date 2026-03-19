import java.util.*;

public class reverse_ll {

    // Inner class for Node
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Linked list properties
    private Node head;
    private Node tail;
    public int size;

    // Add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // Add at end
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // Add at a specific position (middle)
    public void addmiddle(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        if (idx >= size) {
            addLast(data);
            return;
        }

        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Remove first node
    public void removefirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        head = head.next;
        if (head == null)
            tail = null;
    }

    // Remove last node
    public void removelast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if (head.next == null) {
            head = tail = null;
            return;
        }

        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
    }

    // Search for a value iteratively
    public boolean itrsearch(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key)
                return true;
            temp = temp.next;
        }
        return false;
    }

    // Print all nodes
    public void printData() {
        if (head == null) {
            System.out.println("empty ll");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void reverse_ll() {
        Node prev = null;
        Node curr = tail = head;

        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        head = prev;

    }

    // Main function to test
    public static void main(String[] args) {
        reverse_ll ll = new reverse_ll();

        ll.addFirst(1);
        ll.printData();

        ll.addFirst(5);
        ll.printData();

        ll.addFirst(10);
        ll.printData();

        ll.addFirst(11);
        ll.printData();

        ll.addLast(6);
        ll.printData();

        ll.addFirst(10);
        ll.printData();

        ll.addmiddle(3, 100);
        ll.printData();

        ll.removefirst();
        ll.removelast();
        ll.printData();

        System.out.println("Search 100: " + ll.itrsearch(100));
        System.out.println("Size = " + ll.size);
        ll.reverse_ll();
        ll.printData();
    }
}
