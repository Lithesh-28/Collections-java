package queueDemo;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> q1 = new LinkedList<>();
        q1.add(1);
        System.out.println(q1.size());

        System.out.println(q1.remove());  // throws Exception if empty
        System.out.println(q1.poll());   //return null if empty

       // System.out.println(q1.element()); // throws exception if empty
        System.out.println(q1.peek());   // returns null

        Queue<Integer> q2 = new ArrayBlockingQueue<>(2);
        System.out.println(q2.add(1));
        System.out.println(q2.offer(2));

        //System.out.println(q2.add(3));  // throws exception
        System.out.println(q2.offer(4)); // return false


    }
}
