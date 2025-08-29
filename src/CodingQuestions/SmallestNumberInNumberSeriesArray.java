package CodingQuestions;

import java.util.TreeSet;

public class SmallestNumberInNumberSeriesArray {
    public static void main(String[] args) {
        int []arr = new int[]{3,23,54,2,45,3,121};
        TreeSet<Integer> ts= new TreeSet<>();
        int smallestInteger = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(smallestInteger>arr[i])
                smallestInteger=arr[i];
        }
        System.out.println(smallestInteger);

    }
}
