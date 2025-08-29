package StreamsAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilteringEmployee {
    public static void main(String[] args) {
        Employees e1 = new Employees("p",34);
        Employees e2 = new Employees("er",85);
        Employees e3 = new Employees("erwre",21);
        Employees e4 = new Employees("sad",13);
        Employees e5 = new Employees("cvt",56);
        Employees e6 = new Employees("hk",99);
        Employees e7 = new Employees("tyu",12);

        List<Employees> list =  new ArrayList<>(Arrays.asList(e1,e2,e3,e4,e5,e6,e7));

        List<Employees> filter = list.stream().filter(e-> (e.age > 20 && e.age<80)).map(e->{
            if(e.age == 56) e.age=500;
            return e;
        }).collect(Collectors.toList());
        System.out.println(filter);
    }
}
