package stringpratices;
import java.util.*;

public class longestandshortest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        String max = a[0];
        String min = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i].length() > max.length()) {
                max = a[i];
            }

            if (a[i].length() < min.length()) {
                min = a[i];
            }
        }

        System.out.println("Longest: " + max);
        System.out.println("Shortest: " + min);
    }
}