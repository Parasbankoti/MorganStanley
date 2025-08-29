package MultiThreadingProblems.DeadlockCondition;

public class Second {
    synchronized void check(First f) {
        System.out.println("inside first class");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        f.takeLock();
    }

    synchronized void takeLock(){
        System.out.println("inside First Lock");
    }
}
