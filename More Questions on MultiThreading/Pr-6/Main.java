// 6. WAP to create threads with different priorities and display their execution.

class A extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " :" + "Java...");
        }
    }
}

class B extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " :" + "Python...");
        }
    }
}

class C extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " :" + "JavaScript...");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("start: main thread");

        A obj1 = new A();
        B obj2 = new B();
        C obj3 = new C();

        obj1.setPriority(1);
        obj2.setPriority(10);
        obj3.setPriority(4);

        obj1.start();
        obj2.start();
        obj3.start();

        System.out.println("end: main thread");

    }
}