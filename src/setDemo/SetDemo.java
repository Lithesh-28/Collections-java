package setDemo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;

public class SetDemo {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();
        set.add(12);
        set.add(1);
        set.add(81);
        set.add(52);

        System.out.println(set);
        System.out.println(set.contains(52));
        System.out.println(set.remove(12));
        System.out.println(set);
        //System.out.println(set.removeAll(set));
        for (int i :set){
            System.out.print(i+" ");
        }

        //for thread safety
        //Set<Integer> i = Collections.synchronizedSet(set); everything will be wrapped in synchronized block reduces performance

        Set<Integer> set1 = new ConcurrentSkipListSet<>();

        Set<Integer> unmodifiable = Set.of(1, 2, 3, 6, 7, 4, 5);

    }
}
