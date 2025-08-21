package setDemo;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetDemo {
    public static void main(String[] args) {

        CopyOnWriteArraySet<Integer> copyOnWriteSet = new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> concurrentSet = new ConcurrentSkipListSet<>(); // Weakly consistent

        for(int i=1;i<=5;i++){
            copyOnWriteSet.add(i);
            concurrentSet.add(i);
        }

        System.out.println(concurrentSet);
        System.out.println(copyOnWriteSet);

        System.out.println("Iterating Through set and adding element: ");
        for (int num : copyOnWriteSet){
            System.out.println("ConcurrentSkipListArraySet: "+num);
            copyOnWriteSet.add(6);
        }
        System.out.println("Iterating Through set and adding element: ");
        for (int num : concurrentSet){
            System.out.println("ConcurrentSkipListArrayList: "+num);
            concurrentSet.add(6);
        }

    }
}
