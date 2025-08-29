package CodingQuestions;

import org.w3c.dom.ls.LSException;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("eat","tea","tan","ate","nat","bat"));
//        [[eat, tea, ate], [bat], [tan, nat]]

        HashMap<String,List<String>>hashmap = new HashMap<>();
        List<List<String>>result = new ArrayList<>();
        for (String s : list) {
            char []arr=s.toCharArray();
            Arrays.sort(arr);
            String sortedArray = new String(arr);
           // System.out.println(sortedArray);

        // =>    hashmap.computeIfAbsent(sortedArray,e-> new ArrayList<>()).add(s);
            /*    List<String> temp = hashmap.computeIfAbsent(sortedArray,e-> new ArrayList<>());
                  System.out.println(temp);
            */
            // line 22 - 32 can be replaced with on single line above
            if(hashmap.containsKey(sortedArray)){
                List<String> array = hashmap.get(sortedArray);
                array.add(s);
                hashmap.put(sortedArray,array);
            }
            else{
                List<String> array = new ArrayList<>();
                array.add(s);
                hashmap.put(sortedArray,array);
            }
        }

        List<List<String>> finalResult = new ArrayList<>(hashmap.values());
        for(Map.Entry<String,List<String>> entry: hashmap.entrySet()){
            List<String> array = entry.getValue();
            result.add(array);
        }

        System.out.println(result);

    }
}
