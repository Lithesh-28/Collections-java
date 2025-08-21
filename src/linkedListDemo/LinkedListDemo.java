package linkedListDemo;

import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements ");
        for(int i=0;i<n;i++){
            list.add(i,sc.nextInt());
        }
        for (Integer l : list){
            System.out.print(l+" ");
        }

        list.addFirst(50);
        list.addLast(100);
        Integer first = list.getFirst();
        Integer last = list.getLast();

        System.out.println("\nThe first element is: "+first);
        System.out.println("The last element is: "+last);

        list.sort((a,b) -> b - a);
        for (Integer l : list)
            System.out.print(l+" ");

    }
}
