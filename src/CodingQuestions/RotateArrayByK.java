package CodingQuestions;

public class RotateArrayByK {

    static void rotate(int []arr,int start,int end){

        for(int i=start,j=end;i<j;i++,j--){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
// things to remember
    /*

        rotateBy can be bigger than arraySize, need to handle this issue.

     */
    public static void main(String[] args) {
        int []arr = new int[]{23,1,21,5,45,32,11,43};
        int rotateBy = 4;
        int arrayLength = arr.length;

        if(rotateBy > arrayLength) rotateBy=rotateBy%arrayLength;

        rotate(arr,0,arrayLength-1);
        rotate(arr,0,rotateBy-1);
        rotate(arr,rotateBy,arrayLength-1);


        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
