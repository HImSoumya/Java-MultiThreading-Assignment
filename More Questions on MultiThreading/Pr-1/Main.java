// 1. WAP to create a custom thread by extending the `Thread` class and print numbers from 1 to 10. 
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + " : " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread mt = new MyThread();
        mt.start();
    }
}