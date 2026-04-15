public class PingPong {
    private static final Object lock = new Object();
    private static boolean pingDran = true;

    public static void main(String[] args) {
        int runden = 10;

        Thread ping = new Thread(() -> {
            for (int i = 0; i < runden; i++) {
                synchronized (lock) {
                    while (!pingDran) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println("Ping");
                    pingDran = false;
                    lock.notifyAll();
                }
            }
        });

        Thread pong = new Thread(() -> {
            for (int i = 0; i < runden; i++) {
                synchronized (lock) {
                    while (pingDran) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println("Pong");
                    pingDran = true;
                    lock.notifyAll();
                }
            }
        });

        ping.start();
        pong.start();
    }
}