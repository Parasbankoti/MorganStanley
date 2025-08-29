package StreamsAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        // remove duplicates from list and print rest elements using streams
        List<Integer> ls = Arrays.asList(12,43,5,54,23,12,45,5);
        // 43 54 23 45

        List<Integer> result = ls.stream().collect(Collectors.groupingBy(e->e,Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1)
                .map(Map.Entry::getKey).toList();
//                .mapToInt(i->i.getValue()).collect(Collectors.toList());
        System.out.println(result);
    }
}
