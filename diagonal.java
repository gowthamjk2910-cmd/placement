package string;
import java.util.*;
public class diagonal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && a[i][j] == 0) {
                    count++;
                }
            }
        }
        if (count == n * (n - 1)) {
            System.out.println("Diagonal Matrix");
        } else {
            System.out.println("Not Diagonal Matrix");
        }
    }
}