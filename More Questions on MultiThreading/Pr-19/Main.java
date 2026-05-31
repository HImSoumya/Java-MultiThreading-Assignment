// 19. WAP to implement producer-consumer problem using `wait()` and `notify()` methods.
class SharedResource {

    int data;
    boolean available = false;

    synchronized void produce(int value) {

        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        data = value;
        available = true;

        System.out.println("Produced : " + data);

        notify();
    }

    synchronized void consume() {

        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println("Consumed : " + data);

        available = false;

        notify();
    }
}

class Producer extends Thread {

    SharedResource sr;

    Producer(SharedResource sr) {
        this.sr = sr;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            sr.produce(i);
        }
    }
}

class Consumer extends Thread {

    SharedResource sr;

    Consumer(SharedResource sr) {
        this.sr = sr;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {
            sr.consume();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        SharedResource sr = new SharedResource();

        Producer p = new Producer(sr);
        Consumer c = new Consumer(sr);

        p.start();
        c.start();
    }
}