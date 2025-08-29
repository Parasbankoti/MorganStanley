package Implementations;

public class Main {


    static {
        System.out.println("Main static");
    }


    Main(){
        System.out.println("main constructor");
    }

    public static void main(String[] args) {

        A a = new A();
        System.out.println("between");
        A b = new A();
        System.out.println("a class");



    }
    public static class A {
            static {
                System.out.println("A static");
            }

        {
            System.out.println("wadawd");
        }

            A(){
                System.out.println("A constructor");
            }

    }
}
