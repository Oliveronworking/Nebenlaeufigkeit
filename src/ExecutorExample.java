import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        executor.submit(() -> {
            System.out.println("Task läuft in: " + Thread.currentThread().getName());
        });

        executor.shutdown();
    }
}