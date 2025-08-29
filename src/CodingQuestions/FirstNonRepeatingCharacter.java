package CodingQuestions;

import java.util.HashMap;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String string = "asdhwiadwjhaksd";
        HashMap<Character,Integer> hashMap = new HashMap<>();

        for(int i=0;i<string.length();i++){
            hashMap.put(string.charAt(i), hashMap.getOrDefault(string.charAt(i),0)+1);
        }

        for (int i = 0; i < string.length(); i++) {
            if(hashMap.get(string.charAt(i)) == 1){
                System.out.println("that char is : " + string.charAt(i));
                break;
            }
        }

    }
}
