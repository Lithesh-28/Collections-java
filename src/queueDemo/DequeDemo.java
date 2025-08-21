package queueDemo;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {
    public static void main(String[] args) {

        Deque<Integer> dq1 = new ArrayDeque<>(); //faster iteration, low memory, no null allowed

        dq1.addFirst(10);
        dq1.addLast(20);

        dq1.offerFirst(5);
        dq1.offerLast(25);

        System.out.println(dq1);
        System.out.println(dq1.peekFirst());
        System.out.println(dq1.peekLast());
        System.out.println();

        dq1.removeFirst();
        dq1.pollLast();

        for (int num : dq1){
            System.out.println(num);
        }

        Deque<Integer> dq2 = new LinkedList<>(); // adding or removing element at the middle is faster


    }
}
