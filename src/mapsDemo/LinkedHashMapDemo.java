package mapsDemo;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String,Integer> lMap = new LinkedHashMap<>(11,0.5f,true); // Doubly linkedlist
        lMap.put("Apple",40);
        lMap.put("Banana",30);
        lMap.put("Orange",50);

        lMap.get("Apple"); // accessed element goes to the end

        Set<Map.Entry<String, Integer>> entries = lMap.entrySet();
        for (Map.Entry<String, Integer> entry : entries){
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }

        HashMap<String,Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap = new LinkedHashMap(hashMap);

        hashMap.put("Lithesh",21);
        hashMap.put("Pavan",22);
        hashMap.put("Chiru",20);

        Integer res1 = hashMap.getOrDefault("Chiru", 0);
        Integer res2 = hashMap.getOrDefault("kiran", 0);
        System.out.println(res1);
        System.out.println(res2);

    }
}
