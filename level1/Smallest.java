package level1;
import java.util.Scanner;

public class Smallest{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        int number1 = scanner.nextInt();

        System.out.print("Enter number 2: ");
        int number2 = scanner.nextInt();

        System.out.print("Enter number 3: ");
        int number3 = scanner.nextInt();

        // Check if the first number is the smallest
        boolean isFirstSmallest = (number1 <= number2) && (number1 <= number3);

        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        scanner.close();
    }
}
