package gitdemo;

public class Main {
    public static void main(String[] args) {
        System.out.println(helloWorld());
        System.out.println(goodbyeWorld());
    }

    private static String helloWorld() {
        return "Hello from branchA!";
    }

    private static String goodbyeWorld() {
        return "Goodbye from branchB";
    }
}