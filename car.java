package oops;
class carr {
	    String colour = "BLUE";
	    int speed = 0;
	    void accelerate() {
	        speed = speed + 100;
	    }
	    void brake() {
	        speed = 0;
	    }
	    void display() {
	        System.out.println("Colour:" + colour);
	        System.out.println("Speed:" + speed);
	    }
	}
	public class car {
	    public static void main(String[] args) {
	        carr c1 = new carr();
	        c1.display();
	        c1.accelerate();
	        c1.display();
	    }
	}

	