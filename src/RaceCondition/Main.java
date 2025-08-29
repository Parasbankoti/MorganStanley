package RaceCondition;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SharedResource sr = new SharedResource();

        Thread t1 = new Thread(()->{
            for (int i=0;i<1000;i++){
                sr.updateCount();
            }
        });

        Thread t2 = new Thread(()->{
            for (int i=0;i<1000;i++){
                sr.updateCount();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(sr.getCount());

    }
}
