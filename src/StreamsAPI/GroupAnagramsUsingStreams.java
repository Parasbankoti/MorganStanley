package StreamsAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAnagramsUsingStreams {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("eat","tea","tan","ate","nat","bat"));
        List<String> words = Arrays.asList("listen", "silent", "enlist", "rat", "tar", "art", "evil", "vile", "live");


        // group anagrams
            Map<String,List<String>> mp = words.stream().collect(Collectors.groupingBy(element->{
                char[] sorted = element.toCharArray();
                Arrays.sort(sorted);
                return new String(sorted);
            }));// by default list is there


        // GroupingBy => tell which base you need the group o be formed with

        Map<Integer,List<String>> lengthMap = words.stream().collect(Collectors.groupingBy(s->s.length()));

        for(Map.Entry<Integer,List<String>> mapp:lengthMap.entrySet()){
            System.out.println(mapp.getKey() + " => " + mapp.getValue());
        }

        for (List<String> value : mp.values()) {
            System.out.println(value);
        }

        Map<Character,Long> characterFrequency = words.stream()
                .flatMap(e-> e.chars().mapToObj(ch->(char) ch))
                .collect(Collectors.groupingBy(
                        element->element,
                    Collectors.counting()
                ));

        String s= "paras";
        System.out.println(s.chars().mapToObj(c->(char)c));





    }
}
