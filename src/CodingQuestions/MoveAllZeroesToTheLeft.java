package CodingQuestions;

import java.util.Arrays;

public class MoveAllZeroesToTheLeft {
    public static void main(String[] args) {
        int []arr = new int[]{1,3,2,0,0,0,21,3,1,0};

        int rightIndex = arr.length-1;

        for(int i= arr.length-1;i>=0;i--){
            if(arr[i] != 0){
                arr[rightIndex] = arr[i];
                rightIndex--;
            }
        }

        while(rightIndex>=0)
            arr[rightIndex--]=0;

        System.out.println(Arrays.toString(arr));
    }
}
