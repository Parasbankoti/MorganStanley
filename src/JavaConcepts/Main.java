package JavaConcepts;

import com.sun.source.tree.BreakTree;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        int[] original = {1, 2, 3};
        //reassign(original);
        //System.out.println(original[0]);

        ThreadPoolExecutor tp = new ThreadPoolExecutor(3,5,
                12, TimeUnit.SECONDS,new ArrayBlockingQueue<>(500));
        CompletableFuture<String> cf = CompletableFuture.supplyAsync(()-> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Paras";
        },tp);

        cf.thenApply((s) -> {
            return s.toUpperCase();
        }).thenAcceptAsync(result -> System.out.println(Thread.currentThread().getName() + " " + result),tp);

        cf.join();
        System.out.println(Thread.currentThread().getName() + " main");


     //   tp.shutdown();
    }
    static void reassign(int[] original) {
        original[0] = 90;
    }
}
