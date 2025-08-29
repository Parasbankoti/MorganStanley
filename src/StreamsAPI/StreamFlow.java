package StreamsAPI;

import java.util.ArrayList;
import java.util.List;

public class StreamFlow {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(2,3,4,4,2,4,32,23));

        list.stream().filter(e-> e%2 != 0)
                .forEach(e-> System.out.println(e));
    }
}
