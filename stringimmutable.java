package string;

public class stringimmutable {

    public static void main(String[] args) {

        String s = "Hello";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                result = result + "$";
            } else {
                result = result + ch;
            }
        }

        System.out.println(result);
    }
}