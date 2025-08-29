package StreamsAPI;

public class Employees implements Comparable<Employees> {
    String name;
    Integer age;

    Employees(String name,Integer age){
        this.name = name;
        this.age = age;
    }

    void print(Employees employees){
        System.out.println(employees.name +" " +employees.name);
    }

    @Override
    public String toString() {
        return "Employees{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Employees o) {
        return this.name.compareTo(o.name);
    }
}
