package oops;

class stu {

    int id = 101;
    String name = "Gowtham";

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class Objectidentifity {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.display();
    }
}