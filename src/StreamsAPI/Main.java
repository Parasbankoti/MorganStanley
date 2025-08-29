package StreamsAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Paras","aamz","animet"));

        List<String> requiredList = list.stream().filter(e ->e.toLowerCase().contains("p")).collect(Collectors.toList());
        System.out.println(requiredList);
    }
}
