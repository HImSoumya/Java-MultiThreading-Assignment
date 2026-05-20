// 3. WAP to create two threads that print numbers simultaneously.
class TA extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread A : " + i);
        }
    }
}

class TB extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread B : " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        TA t1 = new TA();
        TB t2 = new TB();

        t1.start();
        t2.start();
    }
}