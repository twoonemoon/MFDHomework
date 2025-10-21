import java.sql.SQLOutput;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        MFD mfd1 = new MFD();

        Thread task1 = new Thread(new Runnable() {
            @Override
            public void run() {
                mfd1.print(5);

            }
        });


        Thread task2 = new Thread(new Runnable() {
            @Override
            public void run() {
                mfd1.scan(4);
            }
        });

        task1.start();
        task2.start();
        try {
            task1.join();
            task2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("отработанно");
    }
}
