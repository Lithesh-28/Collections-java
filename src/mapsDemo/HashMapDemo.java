package mapsDemo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(2,"Lithesh");
        map.put(3,"Pavan");
        map.put(4,"Chiru");

        System.out.println(map);
        String student = map.get(2);
        System.out.println(student);

        System.out.println(map.containsKey(3));
        System.out.println(map.containsKey(5));
        System.out.println(map.containsValue("Chiru"));

        //Set<Integer> s = map.keySet();
        for (int a : map.keySet()){
            System.out.print(map.get(a)+" ");
        }
        System.out.println();
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries){
            entry.setValue(entry.getValue().toUpperCase());
        }
        System.out.println(map);



    }
}
