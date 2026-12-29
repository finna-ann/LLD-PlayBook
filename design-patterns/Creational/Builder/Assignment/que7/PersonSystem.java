package Creational.Builder.Assignment.que7;

class Person{
    private String name;
    private int age;
    private String city;

    Person(PersonBuilder builder){
        this.name = builder.name;
        this.age = builder.age;
        this.city = builder.city;
    }

    public String toString(){
        return
                """
               ===================================
                 Name         : %s
                 Age          : %d
                 City         : %s
               ===================================""".formatted(
                        name, age, city
                );
    }
}



class PersonBuilder {
    String name;
    int age;
    String city;

    public PersonBuilder setName(String name){this.name = name; return this;}
    public PersonBuilder setAge(int age){this.age = age; return this;}
    public PersonBuilder setCity(String city){this.city = city; return this;}

    public Person build(){
        return new Person(this);
    }
}

public class PersonSystem {
    public static void main(String[] args) {
        Person p1 = new PersonBuilder().setAge(21).setName("Ann").setCity("Berlin").build();
        System.out.println(p1);
    }
}
