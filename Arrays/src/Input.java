import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //array of primitive
        int[] arr = new int[5];
        arr[0] = 23;
        System.out.println(arr[0]);

        // input using for loop
//        for(int i = 1; i < arr.length; i++) {
//            arr[i] = in.nextInt();
//
//        }
//        System.out.println(Arrays.toString(arr));



        // for (int num : arr) { // for every element in array, print the element
         //  System.out.println(num + " "); // hre num represents element of the array
        // }
      // System.out.println(arr[5]); // index out of bound error

        //array of objects
        String[] str = new String[4];
        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));

        // modify
        str[1] =  "saiyam";
        System.out.println(Arrays.toString(str));

    }
}
