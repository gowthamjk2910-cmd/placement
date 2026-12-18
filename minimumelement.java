package gowtham2;

public class minimumelement {

    public static void main(String[] args) {

        int arr[] = {10, 50, 30, 80, 20};

        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Minimum = " + min);
    }
}