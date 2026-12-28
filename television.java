package oops;
class tv {
    String colour = "BLACK";
    int volume = 0;
    void increaseVolume() {
        volume = volume + 10;
    }
    void decreaseVolume() {
        volume = volume - 10;
    }
    void display() {
        System.out.println("Colour: " + colour);
        System.out.println("Volume: " + volume);
    }
}

public class television {
    public static void main(String[] args) {
        tv t1 = new tv();
        t1.display();
        t1.increaseVolume();
        t1.display();
    }
}