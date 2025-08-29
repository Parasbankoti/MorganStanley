package MultiThreadingProblems;

import java.util.concurrent.CompletableFuture;

public class RunThreadsPriorityWise {
    public static void main(String[] args) {
        Thread t1 = new Thread(()-> System.out.println("thread 1 running"));
        Thread t2 = new Thread(() -> System.out.println("thread 2 running"));

//        t2.start();
//        t1.start();
//        try {
//            t2.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        CompletableFuture<String> cf = CompletableFuture.supplyAsync(()->{
            return "Paras";
        });

        cf.thenApply((s) -> s.toUpperCase()).thenAccept((s)-> System.out.println(s));

    }
}
