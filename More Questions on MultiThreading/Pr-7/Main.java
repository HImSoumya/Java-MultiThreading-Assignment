// 7. WAP to display current thread details such as thread name, ID, priority, and group.

public class Main {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getPriority());
        System.out.println(Thread.currentThread().getThreadGroup());
    }
}