package JavaConcepts.AmbuigityInInterface;

public interface Engine {
    default void start(){
        System.out.println("start engine");
    };
}
