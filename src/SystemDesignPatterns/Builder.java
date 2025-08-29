package SystemDesignPatterns;

public class Builder {
    public static void main(String[] args) {
        BuilderClass bd = new BuilderClass.InnerClass(23).setEmail("asd").build();

    }
}
