package de.lubowiecki.tests;

public class Test2b_1 {

    public static void main(String[] args) {

        Person stu = new Student(); // Student IS-A Person
        // stu.read(); // Über die Person-Referenz nicht sichtbar

        Student stu2 = (Student)stu;
        stu2.read();

        ((Student) stu).read();

        int i = 0x12; // Hex -> 18
        i = 012; // Oktal -> 10
        //i = 018; // Error: Nur 0 bis 7 erlaubt
        i = 0b11; // Binär -> 3
        //i = 0b12; // Error: nur 1 und 0 erlaubt
    }

}

class Person {

    public Person() {
    }
}

class Student extends Person {

    // Default-Konstruktor
//    public Student() {
//        super();
//    }

    public void read() {
        //...
    }
}

