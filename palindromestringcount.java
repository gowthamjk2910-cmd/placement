package stringpratices;
import java.util.*;

public class palindromestringcount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            String rev = "";
            for (int j = a[i].length() - 1; j >= 0; j--) {
                rev = rev + a[i].charAt(j);
            }
            if (a[i].equals(rev)) {
                count++;
            }
        }

        System.out.println(count);
    }
}