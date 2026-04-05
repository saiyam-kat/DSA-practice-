public class Main{
    public static void main(String[] args) {

        /*
        Synatax of if statement:
        if (boolean expression T or F ) {
               //body
         } else {
             do this
         }
        */

        int salary =  25400;
//        if (salary  > 10000) {
//            salary = salary + 10000;
//        } else {
//            salary = salary + 20000;
//        }
//
        if ( salary > 10000) {
            salary += 2000;
        } else if (salary > 20000) {
            salary += 3000;
        } else {
            salary += 1000;
        }


        System.out.println(salary);


    }
}