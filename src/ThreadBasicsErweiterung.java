public class ThreadBasicsErweiterung {
    public static void main(String[] args) throws InterruptedException {
        Thread zaehler = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Zähler-Thread: " + i);
                try {
                    Thread.sleep(500);
                    Thread.yield();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        zaehler.setPriority(Thread.MAX_PRIORITY);
        zaehler.start();

        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("Buchstaben-Thread: " + c);
            Thread.sleep(500);
        }

        zaehler.join();
        System.out.println("Beide Threads fertig!");
    }
}