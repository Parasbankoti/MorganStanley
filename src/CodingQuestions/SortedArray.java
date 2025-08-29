package CodingQuestions;

import java.util.Arrays;

public class SortedArray {
    public static void main(String[] args) {
        int []arr = {-5,-3,-2,1,4,6,8};
        // result = 1,4,9,16,25,36
        int left = 0,length = arr.length,right=length-1;

        while(left<right){
            int leftSquare = arr[left]*arr[left];
            int rightSquare = arr[right]*arr[right];

            if(leftSquare>rightSquare){
                int temp = arr[right];
                arr[right]=arr[left];
                arr[left]=temp;
                arr[right] = leftSquare;

            }
            else{
                arr[right]=rightSquare;
            }
            right--;
        }
        System.out.println(Arrays.toString(arr));

    }
}
