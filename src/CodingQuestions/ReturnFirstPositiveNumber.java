package CodingQuestions;

import java.util.Arrays;

public class ReturnFirstPositiveNumber {
    public static void main(String[] args) {
//         [-1, 0, 1, 6, 7]

        int []arr = new int[]{1,-1,-5, 2, 6, 9, 3};

        for(int i=0;i< arr.length;i++){
            if(arr[i] >0 && arr[i]<= arr.length){
                int temp = arr[arr[i]-1];
                arr[arr[i]-1]=arr[i];
                arr[i]=temp;
            }
            System.out.println(Arrays.toString(arr));
        }

        for(int i=0;i< arr.length;i++){
           if(arr[i] != i+1){
               System.out.println(i+1);
               break;
           }
        }

    }
}
