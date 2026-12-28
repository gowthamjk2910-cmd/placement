package string;
import java.util.*;
public class secondhighest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            if (a[i] > max) {
                second = max;
                max = a[i];
            }
            else if (a[i] < max && a[i] > second) {
                second = a[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second highest not found");
        }
        else {
            System.out.println("Second Highest = " + second);
        }
    }
}