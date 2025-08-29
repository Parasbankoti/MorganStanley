package JavaConcepts.HashEquals;

import java.util.Objects;

public class Student {
    String name;
    Integer id;

    public Student(String name, Integer id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null) return false;

        if(!(obj instanceof Student)) return false;
        Student newStudent = (Student) obj;
        return  newStudent.id.equals(id);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }
}
