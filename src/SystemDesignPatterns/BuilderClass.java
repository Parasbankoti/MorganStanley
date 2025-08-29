package SystemDesignPatterns;

public class BuilderClass {
    int primary;
    int id;
    String name;
    String emailId;

    public BuilderClass(InnerClass builder) {
        this.primary = builder.primary;
        this.id = builder.id;
        this.name = builder.name;
        this.emailId = builder.emailId;
    }

    public static class InnerClass {
        int primary;
        int id;
        String name;
        String emailId;

        InnerClass(int primary){
            this.primary = primary;
        }

        InnerClass setId(int id){
            this.id = id;
            return this;
        }
        InnerClass setName(String name){
            this.name = name;
            return this;
        }

        InnerClass setEmail(String emailId){
            this.emailId = emailId;
            return this;
        }

        BuilderClass build(){
            return new BuilderClass(this);
        }





    }



}
