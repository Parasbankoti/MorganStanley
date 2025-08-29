package CodingQuestions;

public class CheckIfStringIsPalindrome {
    public static void main(String[] args) {
        String str = "rackklecar";
        int []arr = new int[26];


        for(char ch : str.toCharArray()){
            Character.toLowerCase(ch);
            arr[ch-'a']++;
        }

        int totalOddElements = 0;

        for(int i=0;i<26;i++){
            if(arr[i]%2 != 0){
                totalOddElements++;
            }
        }
        if(totalOddElements > 1) System.out.println("false");
        else System.out.println("true");
    }
}
