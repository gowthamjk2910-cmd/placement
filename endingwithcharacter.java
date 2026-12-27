package stringpratices;
import java.util.*;

public class endingwithcharacter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }

        char ch = sc.next().charAt(0);
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i].charAt(a[i].length() - 1) == ch) {
                count++;
            }
        }

        System.out.println(count);
    }
}