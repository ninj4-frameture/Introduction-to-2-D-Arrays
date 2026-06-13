import java.util.Scanner;

public class Main {
    // main method
    public static void main(String[] args) {
        // Scanner object to handle user input
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int n = input.nextInt();
        System.out.println("Enter the number of columns:");
        int m = input.nextInt();
        // create a 2d array
        int[][] arr = new int[n][m];
        // ask the user to enter the number in the array
        System.out.println("Enter the numbers in the array:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // store each element in the array
                arr[i][j] = input.nextInt();
            }
        }
        // display all the elements in the array
        System.out.println("Array Elements are:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            // print a new line
            System.out.println();
        }
    }
}