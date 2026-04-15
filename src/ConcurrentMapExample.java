import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentMapExample {
    static ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

    public static void main(String[] args) throws Exception {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < 10; i++) {
            threads[i] = new Thread(() -> {
                String name = Thread.currentThread().getName();
                for (int j = 0; j < 10000; j++) {
                    map.merge(name, 1, Integer::sum);
                }
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        map.forEach((name, count) ->
                System.out.println(name + " -> " + count));
    }
}