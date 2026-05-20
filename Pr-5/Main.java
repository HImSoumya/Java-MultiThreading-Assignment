// 5. WAP to create a thread that prints numbers from 1 to 10. 
public class Main {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
            }
        });
 
        thread.start();
    }
}
