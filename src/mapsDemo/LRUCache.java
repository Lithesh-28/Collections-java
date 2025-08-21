package mapsDemo;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K,V> extends LinkedHashMap<K,V> {

    private int capacity;

    public LRUCache(int capacity){
        super(capacity,0.75f,true);
        this.capacity=capacity;
    }


    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        LRUCache<String , Integer> map = new LRUCache<>(3);
        map.put("Lithesh",21);
        map.put("Pavan",21);
        map.put("Chiru",21);
        map.get("Lithesh");
        map.put("Kiran",21);

        System.out.println(map);
    }
}
