package CodingQuestions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CustomComparator {
    public static void main(String[] args) {
        String str = "cnccnnewwnqrntt";
        // result = "nnnnncccttwweqr
        HashMap<Character,Integer> mp = new HashMap<>();
        for(Character ch :str.toCharArray()){
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }

        List<Map.Entry<Character,Integer>> list = new ArrayList<>(mp.entrySet());
        String result =  list.stream()
                .sorted((e1,e2)-> {
                    int freq = e2.getValue().compareTo(e1.getValue());
                    if (freq != 0) {
                        return freq;
                    }
                    return e1.getKey().compareTo(e2.getKey());
                    })
                .map(e->{
                    StringBuilder sb = new StringBuilder();
                    for(int i=0;i<e.getValue();i++)
                        sb.append(e.getKey());
                    return sb.toString();
                }).collect(Collectors.joining());

        System.out.println(result);
    }
}
