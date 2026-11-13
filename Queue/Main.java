package Queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<Integer> qu = new PriorityQueue<>();
        qu.add(10);
        qu.add(15);
        qu.add(10);
        qu.add(20);
        qu.add(5);
        System.out.println("Queue: " + qu);
        System.out.println("Queue Size: " + qu.size());
        System.out.println("Queue Peek: " + qu.peek());
        System.out.println("Queue Poll: " + qu.poll());
        System.out.println("Queue After Poll: " + qu);
        System.out.println("Queue Size After Poll: " + qu.size());
        System.out.println("Queue " + qu.element());
        while (!qu.isEmpty()) {
            System.out.println(qu.poll());
        }
    }
}
