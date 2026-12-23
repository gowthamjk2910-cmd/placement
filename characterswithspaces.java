package string;

public class characterswithspaces {

    public static void main(String[] args) {

        String s = "Hello";
        char ch = 'e';
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                found = true;
                break;
            }
        }

        if (found == true) {
            System.out.println("Character Found");
        } else {
            System.out.println("Not Found");
        }
    }
}