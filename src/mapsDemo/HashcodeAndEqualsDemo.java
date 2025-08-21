package mapsDemo;

import java.util.HashMap;
import java.util.Objects;

class Student{
    private String name;
    private int id;

    public Student(String name, int id){
        this.name=name;
        this.id= id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,id);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)       // If both references point to the same object → equal
            return true;
        if(obj == null)       // If comparing with null → not equal
            return false;
        if(getClass()!= obj.getClass())      // If obj is not a Student → not equal
            return false;

        Student other = (Student) obj;      // Type casting
        return id == other.getId() && Objects.equals(name, other.getName());
    }

    @Override
    public String toString() {
        return "id :"+id+" name: "+name;
    }
}

public class HashcodeAndEqualsDemo {
    public static void main(String[] args) {
        HashMap<Student,String> map = new HashMap<>();
        Student s1 = new Student("lithesh",1);
        Student s2 = new Student("pavan",2);
        Student s3 = new Student("lithesh",1);

        map.put(s1,"Engineer");
        map.put(s2,"Designer");
        map.put(s3,"Manager");

        System.out.println("Size of the map is: "+map.size());
        System.out.println("Value of s1: "+map.get(s1));
        System.out.println("Value of s3: "+map.get(s3));

        System.out.println(s1);
    }
}
