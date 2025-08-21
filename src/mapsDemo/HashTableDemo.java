package mapsDemo;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {
        //HashMap<Integer,String> map = new HashMap<>();  not Synchronized provides incorrect output
        Hashtable<Integer,String> map = new Hashtable<>();

        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++)
                map.put(i,"Thread-1");
        });
        Thread t2 = new Thread(()->{
            for(int i=1000;i<2000;i++)
                map.put(i,"Thread-1");
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Final size of the map is: "+map.size());

    }
}
