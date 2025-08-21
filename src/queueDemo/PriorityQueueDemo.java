package queueDemo;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        //not sorted but priority for the lowest element
        //based on natural ordering while accessing or anu queue operations

        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)->b-a);
        queue.add(8);
        queue.add(20);
        queue.add(23);
        queue.add(4);
        queue.add(6);

        System.out.println(queue);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
