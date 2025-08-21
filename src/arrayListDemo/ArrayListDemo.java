package arrayListDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter the array elements :");
        for (int i=0;i<n;i++){
            list.add(i, sc.nextInt());
        }
        for(Integer l : list){
            System.out.print(l+",");
        }
        Collections.sort(list,(a,b)-> a%10 - b%10 );
        System.out.println("\n"+list);



    }
}
