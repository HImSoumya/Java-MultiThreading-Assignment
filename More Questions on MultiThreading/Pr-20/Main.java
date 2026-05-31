// 20. WAP to demonstrate inter-thread communication using `wait()`, `notify()`, and `notifyAll()` methods.
class Message {

    private boolean available = false;

    synchronized void receive() {

        while (!available) {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting...");
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println(Thread.currentThread().getName() + " received the message");
        available = false;
    }

    synchronized void send() {

        System.out.println("Sender sent the message");

        available = true;

        notifyAll(); // Wake up all waiting threads
    }
}

class Receiver extends Thread {

    Message msg;

    Receiver(Message msg, String name) {
        super(name);
        this.msg = msg;
    }

    @Override
    public void run() {
        msg.receive();
    }
}

class Sender extends Thread {

    Message msg;

    Sender(Message msg) {
        this.msg = msg;
    }

    @Override
    public void run() {

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        msg.send();
    }
}

public class Main {

    public static void main(String[] args) {

        Message msg = new Message();

        Receiver r1 = new Receiver(msg, "Receiver-1");
        Receiver r2 = new Receiver(msg, "Receiver-2");

        Sender s1 = new Sender(msg);

        r1.start();
        r2.start();
        s1.start();
    }
}