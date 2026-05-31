// 2. WAP to create a thread by implementing the `Runnable` interface and print alphabets from A to Z.
class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (char c = 'A'; c <= 'Z'; c++) {
            System.out.println(c);
        }
    }
}

public class Main {

    public static void main(String[] args) {
        MyRunnable mr = new MyRunnable();
        Thread th = new Thread(mr);

        th.start();
    }
}