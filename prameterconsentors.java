package oops;

class Student1 {

    int id;
    String name;

    Student1(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class prameterconsentors {

    public static void main(String[] args) {

        Student1 s1 = new Student1(101, "Arun");
        Student1 s2 = new Student1(102, "Priya");
        Student1 s3 = new Student1(103, "Anu");

        s1.display();
        s2.display();
        s3.display();
    }
}