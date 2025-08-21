package mapsDemo;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args) {
        Map<String ,Integer> map1 = new HashMap<>();
        map1.put("A",64);
        map1.put("B",65);

        Map<String, Integer> map2 = Collections.unmodifiableMap(map1);
        System.out.println(map2);
        //map2.put("C",66);

        Map<String, Integer> map3 = Map.of("D", 67, "E", 68, "F", 69);
        System.out.println(map3);
        //map3.put("G",70);

        Map<String, Integer> map4 = Map.ofEntries(Map.entry("C", 66), Map.entry("G", 70));
        System.out.println(map4);


    }
}
