package StreamsAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListQuestion {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("aanaya","paras","aandman","hello"));
//        {aanaya=[a, n, y], aandman=[a, n, d, m]}

        Map<String,  List<Character>> map = list.stream().filter(s -> s.startsWith("aa"))
                .collect(Collectors.toMap(
                        str->str,
                        str->str.chars().mapToObj(c->(char) c).distinct().collect(Collectors.toList())
                ));

        System.out.println(map);

    }
}
