package mapsDemo;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnumMapDemo {
    public static void main(String[] args) {

        //the Elements are stored in Array as same as the enum
        //no hashing
        //contains index or ordinal
        //Faster than hashmap and memory efficient

        Map<Day,String> map = new EnumMap<>(Day.class);
        map.put(Day.SUNDAY,"Sleep");
        map.put(Day.WEDNESDAY,"Gym");
        map.put(Day.FRIDAY,"Gym");
        map.put(Day.MONDAY,"Work");
        System.out.println(map);

    }
}
enum  Day{
    MONDAY, TUESDAY , WEDNESDAY , THURSDAY , FRIDAY , SATURDAY , SUNDAY
}
