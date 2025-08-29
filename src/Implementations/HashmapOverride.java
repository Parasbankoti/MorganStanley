package Implementations;

import java.util.HashMap;
import java.util.HashSet;

public class HashmapOverride {
    public static void main(String[] args) {
        Employees e = new Employees("paras",32);
        Employees e2 = new Employees("rahul",32);

        HashMap<Employees ,Integer> mp = new HashMap<>();
        mp.put(e,12);
        mp.put(e2,90);
        System.out.println(e.equals(e2));
        System.out.println(mp.size());
        System.out.println(mp.get(e));
        HashSet<Employees> set = new HashSet<>();
        set.add(e);
        set.add(e2);
        System.out.println(set.size());
    }
}
