package string;
import java.util.regex.*;
public class reguarexpression {

	    public static void main(String[] args) {

	        String s = "12345";

	        if (s.matches("[0-9]+")) {
	            System.out.println("Only Numbers");
	        } else {
	            System.out.println("Contains Other Characters");
	        }
	    }
	}