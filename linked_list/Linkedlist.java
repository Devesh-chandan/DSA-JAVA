import org.w3c.dom.Node;

public class Linkedlist {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node head;
    public Node tail;
    public static int size;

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

    public void addmiddle(int idx, int data) {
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

    public int removefirst() {

        if (size == 0) {
            System.out.println("epmty ll");
            return Integer.MIN_VALUE;

        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;

        }
        int val = head.data;
        head = head.next;
        size--;

        return val;

    }

    public int removelast() {
        if (size == 0) {
            System.out.print("empty ll");
            return Integer.MIN_VALUE;

        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;

        }
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;

        }
        int val = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;

    }

    public void remove_nth_node_from_end(int n) {
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }
        if (n == sz) {
            head = head.next;// to remove head(remove first)
            return;
        }
        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;

    }

    public int itrsearch(int key) {
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;

            }
            temp = temp.next;
            i++;
        }
        return -1;

    }

    public int helper_rec(Node head, int key) {
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 0;
        }
        int idx = helper_rec(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;

    }

    public int recSearch(int key) {
        return helper_rec(head, key);

    }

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

    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addFirst(1); // 1->null
        ll.printData();
        ll.addFirst(5); // 5->1->null
        ll.printData();
        ll.addFirst(10); // 10->5->1->null
        ll.printData();
        ll.addFirst(11); // 11->10->5->1->null
        ll.printData();
        ll.addLast(6); // 11->10->5->1->6->null
        ll.printData();
        ll.addFirst(10); // 10->11->10->5->1->6->null
        ll.printData();
        ll.addmiddle(3, 100); // 10->11->10->100->5->1->6->null
        ll.printData();
        ll.removefirst(); // 11->10->100->5->1->6->null
        ll.removelast(); // 11->10->100->5->1->nulls
        ll.printData();

        System.out.println(ll.itrsearch(3));
        System.out.println("size =" + ll.size);

        ll.remove_nth_node_from_end(2);
        ll.printData();
    }

}
