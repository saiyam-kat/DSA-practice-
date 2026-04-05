public class loop {
    public static void main(String[] args) {
//        int a = 10;
//        if (a == 10){
//            System.out.println(" hello world");
//        }
//        int count = 1 ;
//        while (count != 5) {
//            System.out.println(count);
//            count++;
//        }

        //for loop
//        for(int count = 1; count != 5;count++) {
//            System.out.println(count);
//        }

        /*
        Syntax of if statements:
        if (boolean expression T or F) {
        // body
        } else {
        // do this
        }
        */

        int salary = 25400;
        if (salary  > 10000) {
            salary = salary + 2000;
        } else {
            salary = salary + 1000;
        }

        System.out.println(salary);
    }
}
