package Creational.Prototype.Approaches.apr2;

interface Cloneable{
    Cloneable clone();
}

class Student implements Cloneable{
    private String name;
    private String age;
    public Student(String name, String age){
        this.name = name;
        this.age = age;
    }
    public Cloneable clone() {
        return new Student(this.name, this.age);
    }
}

public class PrototypeApproach {
    public static void main(String[] args) {
        Student s1 = new Student("John", "123");
        Cloneable s2 = s1.clone();
        System.out.println(s2);
    }
}
