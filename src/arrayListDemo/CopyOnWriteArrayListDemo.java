package arrayListDemo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) {
        //ArrayList<String> cList = new ArrayList<>();  Error
        CopyOnWriteArrayList<String> cList = new CopyOnWriteArrayList<>();
        cList.add("Banana");
        cList.add("Eggs");
        cList.add("Apple");
        cList.add("Bread");

        for(String s : cList){
            System.out.print(s+" ");
            //Adding element while reading
            if(s.endsWith("Eggs")){
                cList.add("Butter");
                System.out.println("\nAdded new element while reading: ");
            }
        }
        System.out.println("Updated list: "+cList);

        //List<String> list = new ArrayList<>(); this gives error
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("item-1");
        list.add("item-2");
        list.add("item-3");

        Thread reader = new Thread(()->{
           try{
               while (true){
                   for (String item : list){
                       System.out.println(item);
                       Thread.sleep(500);
                   }
               }
           }catch(InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });

        Thread writer = new Thread(()->{
           try{
               Thread.sleep(500);
               list.add("item-4");
               System.out.println("Added new item-4");

               Thread.sleep(500);
               list.remove("item-1");
               System.out.println("Removed item-1");
           }catch(InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });

        reader.start();
        writer.start();
    }
}
