class Person {
    String name;
    int age;

    // Parameterized constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Name: " + this.name + ", Age: " + this.age);
    }

    public static void main(String[] args) {
        // Creating two objects with different values
        Person person1 = new Person("Alice", 25);
        Person person2 = new Person("Bob", 30);
    }
}
