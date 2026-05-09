//construction---non perameter &  perameter & copy constructor

class Student {
    String name;
    int age;

    // perameter constructor
    // Student(String name, int age){
    // this.name=name;
    // this.age=age;
    // }
    // copy constructor
    Student(Student s2) {
        this.name = s2.name;
        this.age = s2.age;
    }

    void printInfo() {
        System.out.println("name: " + name);
        System.out.println("age: " + age);
    }

    Student() {

    }
}

public class Two {
    public static void main(String[] args) {
        // Student s1 = new Student("Apu", 20);
        Student s1 = new Student();
        s1.name = "apur";
        s1.age = 22;

        Student s2 = new Student(s1);
        s2.printInfo();
    }
}