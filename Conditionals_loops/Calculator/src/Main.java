import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        for (int num = 1; num <= 5; num += 2) {
//            System.out.println(num);
//        }

        Scanner in = new Scanner(System.in);
//        int n = in.nextInt();
//
//        for (int num = 0; num<= n; num++) {
//            System.out.println(num);
//        }

        // while loops

        int num = 1;
        while (num <= 5) {
            System.out.println(num);
            num += 1;
        }

        int n= 1;
        do {
            System.out.println(n);
            n++;
        } while (n <=5);






    }
}