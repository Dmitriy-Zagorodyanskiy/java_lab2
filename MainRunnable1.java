import java.util.Random;

public class MainRunnable1 {
    public static void main(String[] args) {
        Random random = new Random();

        // Створюємо потік через Runnable
        Thread thread = new Thread(new MyRunnable());
        thread.start();

        // Основний потік (main)
        for (int i = 0; i < 10; i++) {
            System.out.println("Main number: " + random.nextInt(100));
            try {
                Thread.sleep(200); // затримка
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Затримка, щоб main завершився останнім
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main finished");
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Runnable says: Hello");
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Runnable finished");
    }
}