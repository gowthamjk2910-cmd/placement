package gowtham2;

public class matrixequal {
    public static void main(String[] args) {

        int a[][] = {{1, 2}, {3, 4}};
        int b[][] = {{1, 2}, {3, 4}};

        int count = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (a[i][j] == b[i][j]) {
                    count++;
                }
            }
        }

        if (count == 4) {
            System.out.println("Equal");
        } else {
            System.out.println("Not Equal");
        }
    }
}