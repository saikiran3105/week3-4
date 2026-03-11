package level2;
import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;

        // Get an integer input from the user and check for Natural Number
        do {
            System.out.print("Enter a natural number (1 or greater): ");
            number = scanner.nextInt();
        } while (number < 1);

        System.out.println("Numbers between 1 and " + number + ":");

        // Using a for loop, iterate from 1 to the number
        for (int i = 1; i <= number; i++) {
            // In each iteration of the loop, print if the number is odd or even
            if (i % 2 == 0) {
                System.out.println(i + " is an even number");
            } else {
                System.out.println(i + " is an odd number");
            }
        }
        scanner.close();
    }
}