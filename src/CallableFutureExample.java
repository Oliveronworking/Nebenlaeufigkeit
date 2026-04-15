import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

public class CallableFutureExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<Integer>> futures = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= 10; i++) {
            final int nr = i;
            futures.add(executor.submit(() -> {
                int zahl = random.nextInt(100);
                System.out.println("Aufgabe " + nr + ": " + zahl);
                Thread.sleep(1000);
                return zahl;
            }));
        }

        int summe = 0;
        for (Future<Integer> future : futures) {
            summe += future.get();
        }

        System.out.println("Summe: " + summe);
        executor.shutdown();
    }
}