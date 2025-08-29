package HashMap;

import java.util.*;

public class Main {
    public static void main(String[] args) {

            HashMap<String,String> map = new HashMap<>();
        map.put("pa","we");
        map.put("rea","rte");
        map.put("pare","adse");
        map.put("pawq","ared");


//        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach();


        // like int and sreing for map the type is Map.Entry<String,String>
        List <Map.Entry<String,String>> entryList = new ArrayList<>(map.entrySet());
//        System.out.println(entryList);
        entryList.sort((e1,e2)->e1.getValue().compareTo(e2.getValue()));
        System.out.println(entryList);
        LinkedHashMap<String,String> linkedHashMap = new LinkedHashMap<>();

        for(Map.Entry<String,String> element : entryList){
            linkedHashMap.put(element.getKey(),element.getValue());
        }
        System.out.println(linkedHashMap);

    }
}
