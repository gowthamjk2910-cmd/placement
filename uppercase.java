package stringpratices;
import java.util.*;

public class uppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        for (int i = 0; i < n; i++) {

            System.out.println(a[i].toUpperCase());
        }
    }
}