import java.util.Arrays;

public class Main3 {

    private static int[] array = {1, 2, 3, 4, 5};

    public static void main(String[] args) {

        ArrayWorker worker = new ArrayWorker(array);

        Thread squareThread = new Thread(() -> worker.squareElements());
        Thread sumThread = new Thread(() -> worker.sumElements());

        squareThread.setName("Потік-Квадрат");
        sumThread.setName("Потік-Сума");

        squareThread.start();
        sumThread.start();

        try {
            squareThread.join();
            sumThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Масив після змін: " + Arrays.toString(array));

        // Правильний результат (послідовний)
        System.out.println("Сума квадратів (звичайний метод): " +
                sumOfSquares(new int[]{1, 2, 3, 4, 5}));
    }

    // Метод без потоків, перевірка
    public static int sumOfSquares(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num * num;
        }
        return sum;
    }
}

class ArrayWorker {
    private int[] array;

    public ArrayWorker(int[] array) {
        this.array = array;
    }

    // Синхр методи
    public synchronized void squareElements() {
        System.out.println(Thread.currentThread().getName() + " почав");

        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * array[i];
            System.out.println(Thread.currentThread().getName() +
                    " -> " + array[i]);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(Thread.currentThread().getName() + " завершив");
    }

    public synchronized void sumElements() {
        System.out.println(Thread.currentThread().getName() + " почав");

        int sum = 0;
        for (int num : array) {
            sum += num;

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(Thread.currentThread().getName() +
                " сума: " + sum);
        System.out.println(Thread.currentThread().getName() + " завершив");
    }
}