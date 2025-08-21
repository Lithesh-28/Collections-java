package garbageCollection;

import java.lang.ref.WeakReference;

public class GC {
    public static void main(String[] args) {
//        Phone phone = new Phone("Iphone",16);
//        System.out.println(phone);
//        System.gc();
//        phone = null;
//        System.out.println(phone);
        WeakReference<Phone> weakReference = new WeakReference<>(new Phone("Nokia",105));
        System.out.println(weakReference.get());
        System.gc();   //Garbage collection
        try{
            Thread.sleep(10000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        System.out.println(weakReference.get());

    }
}
class Phone{
    String brand;
    int model;

    public Phone(String brand, int model){
        this.brand=brand;
        this.model=model;
    }

    @Override
    public String toString() {
        return "Phone[" +
                "brand='" + brand + '\'' +
                ", model=" + model +
                ']';
    }
}