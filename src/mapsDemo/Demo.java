package mapsDemo;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Apple",50);
        map.put("Banana",20);
        map.put("Grapes",10);
        map.put("Mango",40);

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
        Collections.sort(entries,(a,b)-> a.getValue()-b.getValue());

        Map<String,Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String,Integer> entry : entries){
            sortedMap.put(entry.getKey(),entry.getValue());
        }

        System.out.println(sortedMap);


    }
}
