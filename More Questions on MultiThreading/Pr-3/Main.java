class Mt extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running...");
        System.out.println("Current Thread" + " : " + Thread.currentThread().getName());
    }
}

public class Main {

    public static void main(String[] args) {
        Mt mt = new Mt();

        System.out.println("Calling run method...");
        mt.run();

        System.out.println();

        System.out.println("Calling start method...");
        mt.start();
    }
}