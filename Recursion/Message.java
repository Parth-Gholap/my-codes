package Recursion;

public class Message {
    public static void main(String[] args) {
        m1();
    }

    public static void m1() {
        System.err.println("Hello world");
        m2();
    }

    public static void m2() {
        System.err.println("Hello world");
        m3();
    }

    public static void m3() {
        System.err.println("Hello world");
        m4();
    }

    public static void m4() {
        System.err.println("Hello world");
    }
}
