import java.util.Scanner;

public class ocarrancecounting {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = in.nextInt();

        System.out.println("Enter the digit to search:");
        int digit = in.nextInt();

        int count = 0;

        // Special case when number is 0
        if (n == 0 && digit == 0) {
            count = 1;
        }

        while (n > 0) {
            int lastDigit = n % 10;

            if (lastDigit == digit) {
                count++;
            }

            n = n / 10; // remove last digit
        }

        System.out.println(digit + " occurred " + count + " times");
    }
}
