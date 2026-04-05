import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();

//        if (fruit.equals("mango")) {
//            System.out.println("King of fruits");
//        }
//        if (fruit.equals("apple")) {
//            System.out.println("a sweet red fruit");
//        }

        switch (fruit) {
            case "Mango" -> System.out.println("King of the fruits");
            case "Apple" -> System.out.println("a sweet red fruit");
            default -> System.out.println("give valid no. of fruit");
        }

    }
}