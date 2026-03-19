// import java.util.ArrayList;

// public class stack {
//     static class Stack {
//         static ArrayList<Integer> list = new ArrayList<>();

//         public static boolean isEmpty() {
//             return list.size() == 0;

//         }

//         // push funct

//         public static void push(int data) {
//             list.add(data);

//         }

//         // pop funct

//         public static int pop() {
//             if (list.size() == 0) {
//                 return -1;

//             } else {
//                 int top = list.get(list.size() - 1);
//                 list.remove(list.size() - 1);
//                 return top;
//             }
//         }

//         // peek funct
//         public static int peek() {
//             if (list.size() == 0) {
//                 return -1;

//             } else {
//                 return list.get(list.size() - 1);
//             }

//         }

//     }

//     public static void main(String args[]) {
//         Stack s = new Stack();
//         s.push(1);
//         s.push(10);
//         while (!s.isEmpty()) {
//             System.out.println(s.peek());
//             s.pop();
//         }

//     }
// }

//stack using linked list

public class stack {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Stack {
        static Node head = null;

        public static boolean isEmpty() {
            return head == null;
        }

        static void push(int data) {
            Node newNode = new Node(data);
            if (isEmpty()) {
                head = newNode;
            } else {
                newNode.next = head;
                head = newNode;
            }
        }

        static int pop() {
            if (isEmpty()) {
                return -1;
            } else {
                int top = head.data;
                head = head.next;
                return top;

            }

        }

        static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return head.data;

        }
    }

    public static void main(String args[]) {

        Stack s = new Stack();
        s.push(1);
        s.push(10);
        s.push(23);
        s.push(89);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }
}
