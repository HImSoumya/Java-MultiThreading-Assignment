// 8. WAP to demonstrate `sleep()` method by printing numbers with time delay.

class A extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + " : " + i);
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

class B extends Thread {
    @Override
    public void run() {
        for (int i = 11; i <= 20; i++) {
            System.out.println(getName() + " : " + i);
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        A th1 = new A();
        B th2 = new B();

        th1.start();
        th2.start();
    }
}