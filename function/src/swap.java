public class swap {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

//        int temp = a;
//        a=b;
//        b=temp;
        Swap(a, b);
        System.out.println(a + " " + b);

        String name ="Saiyam Katiyar";
        changeName(name);
        System.out.println(name);
    }
    static void changeName(String name) {
        name = "Sahaj shukla";
    }
    static void Swap(int num1, int num2) {
        int temp = num1;
         num1=num2;
         num2=temp;
    }

}
