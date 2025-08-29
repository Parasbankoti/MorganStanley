package RaceCondition;

public class SharedResource {
    int count =0;

    synchronized void updateCount(){
        count++;
    }

    int getCount(){
        return count;
    }

}
