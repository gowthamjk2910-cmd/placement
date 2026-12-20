package gowtham2;

public class sparsematrix {
    public static void main(String[] args) {

        int a[][] = {
            {0, 0, 3},
            {0, 0, 0},
            {4, 0, 0}
        };

        int count = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] == 0) {
                    count++;
                }
            }
        }

        if (count > 4) {
            System.out.println("Sparse Matrix");
        } else {
            System.out.println("Not Sparse Matrix");
        }
    }
}