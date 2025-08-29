package CodingQuestions;

// 0,1,1,2,3,5,8,
public class Fibonacci {
    public static void main(String[] args) {
        int n=7;
        int result = fibo(n);
        System.out.println(result);
    }

    private static int fibo(int n) {
        if(n<=1) return n;
        return fibo(n-1)+fibo(n-2);
    }
}
