package StreamsAPI;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ParagraphFrequency {
    public static void main(String[] args) {
        String str = "Aloom is a very good boy he is always hard working naf fly";
        Map<Character,Long> mp= str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()));

        for (Map.Entry<Character,Long> v : mp.entrySet()) {
            System.out.println(v.getKey() +" = " +v.getValue());
        }

        List<Map.Entry<Character,Long>> lst = mp.entrySet().stream()
                .sorted((e1,e2)->e2.getValue().compareTo(e1.getValue()))
                .toList();

        System.out.println(lst);


    }
}
