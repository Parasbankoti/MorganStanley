package CodingQuestions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountCharacterFrequency {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Apple","cat","dinasouras","helloKitty","zzzzzzzz"));

        HashMap<Character,Integer>map = new HashMap<>();
        for (String element: list) {
            char[] charArray = element.toCharArray();

            for (int i = 0; i < charArray.length; i++) {
                map.put(charArray[i], map.getOrDefault(charArray[i],0)+1);
            }
        }
        List<Map.Entry<Character,Integer>> sortedList = new ArrayList<>(map.entrySet());
        sortedList.sort((e1,e2)-> e2.getValue()- e1.getValue());
        System.out.println(sortedList);
    }
}
