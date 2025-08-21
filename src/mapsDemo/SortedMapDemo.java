package mapsDemo;

import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {
        SortedMap<Integer,String> map = new TreeMap<>((a,b)->b - a);  //provides range of maps or submaps
        map.put(101,"Lithesh");
        map.put(105,"Pavan");
        map.put(102,"Kiran");
        map.put(103,"Rahul");
        map.put(100,"Chiru");

//        System.out.println(map);
//        System.out.println(map.firstKey());
//        System.out.println(map.headMap(104));    //Excluded
//        System.out.println(map.tailMap(102));


        NavigableMap<Integer,String> navigableMap =  new TreeMap<>();  // Provides a closest value for a specifies key

        navigableMap.put(1,"One");
        navigableMap.put(5,"Five");
        navigableMap.put(3,"Three");

        System.out.println(navigableMap.higherKey(1));
        System.out.println(navigableMap.lowerKey(4));
        System.out.println(navigableMap.ceilingKey(4));
        System.out.println(navigableMap.floorKey(4));
        System.out.println(navigableMap.higherEntry(1));
        System.out.println(navigableMap.descendingMap());


    }
}
