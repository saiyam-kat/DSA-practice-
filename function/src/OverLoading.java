import java.util.Arrays;

public class OverLoading {
    public static void main(String[] args) {
        fun(67);
        fun("saiyam katiyar");
        //demo();
    }

    static void demo(int ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void demo(String ...v) {
        System.out.println(Arrays.toString(v));
    }

    static void fun(int a) {
        System.out.println(a);
    }

    static int fun(String name) {
        System.out.println(name);
        return 0;
    }

}
