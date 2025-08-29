package CodingQuestions;

public class Test {
    class A {
        public static void method1() {
            System.out.println("A");
        }
    }

    class B extends A {
        public static void method1() {
            System.out.println("B");
        }
    }
    public static void main(String[] args) {
        B.method1();



    }
}
