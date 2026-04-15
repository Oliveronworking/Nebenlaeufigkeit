import java.util.concurrent.*;

public class ScheduledExecutorExample {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);

        // Einmalig nach 1 Sekunde
        Callable<String> callableTask = () -> {
            System.out.println("Einmaliger Task: " + Thread.currentThread().getName());
            return "done";
        };
        executorService.schedule(callableTask, 1, TimeUnit.SECONDS);

        // Wiederkehrend: start nach 100ms, dann alle 450ms
        Runnable runnableTask = () -> {
            System.out.println("Wiederkehrender Task: " + Thread.currentThread().getName());
        };
        executorService.scheduleAtFixedRate(runnableTask, 100, 450, TimeUnit.MILLISECONDS);

        // 3 Sekunden laufen lassen, dann beenden
        Thread.sleep(3000);
        executorService.shutdown();
    }
}