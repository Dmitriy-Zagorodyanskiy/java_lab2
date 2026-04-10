import java.util.Random;

public class MainThread1 {
    public static void main(String[] args) {
        Random random = new Random();

        MyThread thread = new MyThread();
        thread.start();

        // main потік
        for (int i = 0; i < 10; i++) {
            System.out.println("Main number: " + random.nextInt(100));
            try {
                Thread.sleep(200);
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

class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Thread says: Hi");
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Thread finished");
    }
}