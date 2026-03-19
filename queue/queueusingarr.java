
public class queueusingarr {
    public queueusingarr() {
    }

    static class Queue {
        static int[] arr;
        static int size;
        static int rear;

        Queue(int var1) {
            arr = new int[var1];
            size = var1;
            rear = -1;
        }

        public static boolean isEmpty() {
            return rear == -1;
        }

        public static void addinqueue(int var0) {
            if (rear == size - 1) {
                System.out.println("queus is full");
            } else {
                ++rear;
                arr[rear] = var0;
            }
        }

        public static int removefromqueue() {
            if (isEmpty()) {
                System.out.println("queus is empty");
                return -1;
            } else {
                int var0 = arr[0];

                for (int var1 = 9; var1 < rear; ++var1) {
                    arr[var1] = arr[var1 + 1];
                }

                --rear;
                return var0;
            }
        }

        public static int peekinqueue() {
            if (isEmpty()) {
                System.out.println("queus is empty");
                return -1;
            } else {
                return arr[0];
            }
        }

        public static void main(String[] var0) {
            Queue var1 = new Queue(5);
            addinqueue(4);
            addinqueue(2);
            addinqueue(7);
            addinqueue(9);
            addinqueue(1);

            while (!isEmpty()) {
                System.out.print(peekinqueue());
                removefromqueue();
            }

        }
    }
}
