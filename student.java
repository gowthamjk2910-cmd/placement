package oops;

class setdata {

    private int rollno;
    private String name;

    public void setData(int r, String n) {

        rollno = r;
        name = n;
    }

    public void display() {

        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
    }
}

public class student {

    public static void main(String[] args) {

        setdata s = new setdata();

        s.setData(101, "sri");

        s.display();
    }
}