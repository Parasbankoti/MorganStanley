package MultiThreadingProblems.DeadlockCondition;

public class First {
    synchronized void  check(Second s)  {
        System.out.println("inside first class");
        try {
            Thread.sleep(1000);

        }
        catch (Exception e){
            e.printStackTrace();
        }
        s.takeLock();
    }

    synchronized void takeLock(){
        System.out.println("inside First Lock");
    }
}
