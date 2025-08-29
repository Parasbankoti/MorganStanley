package JavaConcepts.AmbuigityInInterface;

public class Car implements Cooler,Engine{
    @Override
    public void start() {
        // either choose one implementaiton from implemented classes, or
            Cooler.super.start();
    }
}
