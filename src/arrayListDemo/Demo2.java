package arrayListDemo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Students{
    private String name;
    private int grade;

    public Students(String name , int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

}
public class Demo2 {
    public static void main(String[] args) {
        List<Students> studs = new ArrayList<>();
        studs.add(new Students("Lithesh",91));
        studs.add(new Students("Akshit",75));
        studs.add(new Students("Pavan",91));
        studs.add(new Students("Chiru",66));

//        studs.sort((a,b)->{
//            if (a.getName().length()>b.getName().length())
//                return -1;
//            else if (a.getName().length()<b.getName().length())
//                return 1;
//            else
//                return 0;
//        });

//        Comparator<Students> com = Comparator.comparing(Students::getGrade).reversed().thenComparing(Students::getName);
        Comparator<Students> com = Comparator.comparing(Students::getName);
        studs.sort(com);
        for(Students s : studs){
            System.out.println(s.getName()+" : "+s.getGrade());
        }
    }
}
