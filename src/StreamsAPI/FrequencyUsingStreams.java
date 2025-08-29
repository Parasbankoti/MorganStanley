package StreamsAPI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyUsingStreams {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("book1","book2","book2","book1","book3"));

        // classifier and downstream
        Map<String,Long> frequency = list.stream().collect(Collectors.groupingBy(s ->s,Collectors.counting()));
        System.out.println(frequency);

        Map<Boolean,Long> length = list.stream().collect(Collectors.groupingBy(s -> s.contains("o") ,Collectors.counting()));
        System.out.println(length);

    }
}
