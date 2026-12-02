import java.util.Scanner;

public class Addnumbers {

    // Method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the value of a : ");
        int a = scanner.nextInt();

        System.out.print("Enter the value of b : ");
        int b = scanner.nextInt();

        // Calling the add method
        int result = add(a, b);

        // Displaying the result
        System.out.println("The sum is: " + result);

        scanner.close();
    }
}
