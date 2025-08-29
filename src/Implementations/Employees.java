package Implementations;


import java.util.Objects;

public class Employees {
    String name;
    Integer id;

    @Override
    public boolean equals(Object obj) {
        if(obj == this) return true;
        if(! (obj instanceof Employees)) return false;
        Employees object = (Employees) obj;

        return Objects.equals(object.id,id);

    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }


    public Employees(String name, int id) {
        this.name = name;
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
