public class Main4 {

    public static void main(String[] args) throws InterruptedException {

        // NEW
        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(1000); // RUNNABLE to TIMED_WAITING
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        System.out.println("t1 state (NEW): " + t1.getState());

        t1.start();

        Thread.sleep(100);
        System.out.println("t1 state (RUNNABLE або TIMED_WAITING): " + t1.getState());


        // WAITING
        Thread t2 = new Thread(() -> {
            try {
                t1.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t2.start();
        Thread.sleep(100);
        System.out.println("t2 state (WAITING): " + t2.getState());


        // BLOCKED
        Object lock = new Object();

        Thread t3 = new Thread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t4 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("t4 отримав lock");
            }
        });

        t3.start();
        Thread.sleep(50); // щоб t3 захопив lock
        t4.start();

        Thread.sleep(100);
        System.out.println("t4 state (BLOCKED): " + t4.getState());


        // TIMED_WAITING
        Thread t5 = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t5.start();
        Thread.sleep(100);
        System.out.println("t5 state (TIMED_WAITING): " + t5.getState());


        // TERMINATED
        t1.join(); // дочекаємось завершення
        System.out.println("t1 state (TERMINATED): " + t1.getState());
    }
}