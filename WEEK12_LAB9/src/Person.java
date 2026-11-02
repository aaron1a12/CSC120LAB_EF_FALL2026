public class Person {

    // Data members
    private String name;
    private int age;

    // Members

    // Default constructor
    public Person() {
        this.name = null;
        this.age = 0;
    }

    // Constructor with args
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return this.name + " is " + this.age + " years old";
    }

    public void incrementAge() {
        this.age++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
} // end of the Person class
