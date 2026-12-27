package stringpratices;
import java.util.*;

public class stringfrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        for (int i = 0; i < n; i++) {
            int count = 0;
            boolean found = false;
            for (int j = 0; j < i; j++) {
                if (a[i].equals(a[j])) {
                    found = true;
                }
            }
            if (found == false) {
                for (int j = 0; j < n; j++) {
                    if (a[i].equals(a[j])) {
                        count++;
                    }
                }

                System.out.println(a[i] + " = " + count);
            }
        }
    }
}