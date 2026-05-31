class MT extends Thread {
    @Override
    public void run() {
        for (char c = 'A'; c <= 'Z'; c++) {
            System.err.println(c);
        }
    }
}

public class Main {

    public static void main(String[] args) {
        System.out.println("main thread start...");

        MT mt = new MT();
        mt.start();

        for (int i = 1; i <= 26; i++) {
            System.out.println(i);
        }

        System.out.println("main thread end...");
    }
}