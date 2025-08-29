package MultiThreadingProblems.DeadlockCondition;

import java.lang.invoke.SwitchPoint;

public class Main {
    public static void main(String[] args) {
        First f = new First();
        Second s = new Second();

        Thread t1 = new Thread(()->f.check(s));
        Thread t2 = new Thread(()-> s.check(f));

        t1.start();
        t2.start();

    }
}
