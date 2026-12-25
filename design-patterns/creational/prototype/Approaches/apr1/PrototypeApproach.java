package Creational.Prototype.Approaches.apr1;

class Student{
    String name;
    int age;
    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }
}

public class PrototypeApproach {
    public static void main(String[] args) {
        Student s1 = new Student("ann",20);
        Student s2 = s1;

    }
}
