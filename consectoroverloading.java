package oops;

class Studentt {
    int id;
    String name;
    int marks;

    Studentt() {
        id = 0;
        name = "Unknown";
        marks = 0;
    }

    Studentt(int i, String n) {
        id = i;
        name = n;
        marks = 0;
    }

    Studentt(int i, String n, int m) {
        id = i;
        name = n;
        marks = m;
    }

    void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}

public class consectoroverloading{
    public static void main(String[] args) {
        Studentt s1 = new Studentt(101,"preethi");
        Studentt s2 = new Studentt(102, "Priya");
        Studentt s3 = new Studentt(103, "Anu", 98);
        s1.display();
        s2.display();
        s3.display();
    }
}