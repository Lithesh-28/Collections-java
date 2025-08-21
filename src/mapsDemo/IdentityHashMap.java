package mapsDemo;

import java.util.HashMap;
import java.util.Map;

public class IdentityHashMap {
    public static void main(String[] args) {

        String key1 = new String("key-1");
        String key2 = new String("key-1");

        Map<String,Integer> map = new java.util.IdentityHashMap<>();
        map.put(key1,1);
        map.put(key2,2);
        System.out.println(key1.equals(key2));
        System.out.println(key1==key2);
        System.out.println(map);
    }
}

