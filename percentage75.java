package string;
import java.util.*;
public class percentage75 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (a[i] > 75) {
                count++;
            }
        }

        double result = (count * 100.0) / n;
        System.out.println("Percentage = " + result);
    }
}