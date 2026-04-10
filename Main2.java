import java.util.Random;

public class Main2 {
    public static void main(String[] args) {
        // Створюємо кілька потоків
        Thread t1 = new Thread(new Worker());
        Thread t2 = new Thread(new Worker());
        Thread t3 = new Thread(new Worker());

        // Даємо їм імена
        t1.setName("Потік-1");
        t2.setName("Потік-2");
        t3.setName("Потік-3");

        // Запускаємо
        t1.start();
        t2.start();
        t3.start();

        // Чекаємо завершення потоків
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main завершився останнім");
    }
}

class Worker implements Runnable {
    @Override
    public void run() {
        Random random = new Random();

        int sum = 0;

        for (int i = 0; i < 5; i++) {
            int num = random.nextInt(100);
            sum += num;

            System.out.println(Thread.currentThread().getName() +
                    " генерує число: " + num);

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Результат роботи потоку
        System.out.println(Thread.currentThread().getName() +
                " результат (сума): " + sum);
    }
}