package CodingQuestions;

import java.util.*;

public class SortBasedOnValuesInMap {
    public static void main(String[] args) {

        HashMap<Integer,String> hashMap = new HashMap<>();
        hashMap.put(23,"paras");
        hashMap.put(223,"aaa");
        hashMap.put(22,"zzz");
        hashMap.put(2133,"wvva");

        List<Map.Entry<Integer,String>> sortedList = new ArrayList<>(hashMap.entrySet());
        sortedList.sort((e1,e2)->e2.getValue().compareTo(e1.getValue()));

      //  System.out.println(sortedList);

        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<>();
        sortedList.forEach(e->lhm.put(e.getKey(),e.getValue()));
        System.out.println(lhm);

    }
}
