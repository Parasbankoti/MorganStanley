package JavaConcepts.AmbuigityInInterface;

public interface Cooler {
    default void start(){
        System.out.println("start cooler");
    };
}
