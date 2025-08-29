package StreamsAPI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EmployeeMain {
    public static void main(String[] args) {
        Employees e1 =new Employees("amnoit",32);
        Employees e2 =new Employees("amnoit",322);
        Employees e3 =new Employees("rahil",54);
        Employees e4 =new Employees("amnoit",1);
        Employees e5 =new Employees("quaam",54);
        Employees e6 =new Employees("apllma",82);
        Employees e7 =new Employees("upma",112);
        Employees e8 =new Employees("nbaii",23);
        Employees e9 =new Employees("zamii",45);
        List<Employees>ls = new ArrayList<>(List.of(e1,e2,e3,e4,e5,e6,e7,e8,e9));
        Collections.sort(ls);
        for (Employees l : ls) {
            System.out.println(l.name);
        }

        List<Employees> list = ls.stream().sorted(Comparator.comparing((Employees e)->e.name).thenComparing(element->element.age)).toList();
        System.out.println(list);



    }
}
