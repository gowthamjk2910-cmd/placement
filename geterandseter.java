package oops;

class Gowtham {

    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class geterandseter {

    public static void main(String[] args) {

        Gowtham g = new Gowtham();

        g.setAge(21);

        System.out.println("Age: " + g.getAge());

    }
