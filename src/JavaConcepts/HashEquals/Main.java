package JavaConcepts.HashEquals;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("paras",12);
        Student s2 = new Student("rahul",13);
        Student s3 = new Student("paras",12);
        HashMap<Student,Integer> studentFrequency = new HashMap<>();
        studentFrequency.put(s1,1);
        studentFrequency.put(s2,2);
        studentFrequency.put(s3,1);

        System.out.println(s1.equals(s3));

        System.out.println(studentFrequency.size());

    }
}
