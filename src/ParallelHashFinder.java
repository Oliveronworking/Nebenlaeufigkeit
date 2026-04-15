import java.security.MessageDigest;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ParallelHashFinder {

    static AtomicBoolean gefunden = new AtomicBoolean(false);
    static AtomicInteger ergebnis = new AtomicInteger(-1);

    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        String basis = "HTL";
        String ziel = "0000";
        int threadAnzahl = Runtime.getRuntime().availableProcessors();

        long start = System.nanoTime();

        Thread[] threads = new Thread[threadAnzahl];
        for (int t = 0; t < threadAnzahl; t++) {
            final int startNonce = t;
            threads[t] = new Thread(() -> {
                int nonce = startNonce;
                while (!gefunden.get()) {
                    try {
                        String hash = sha256(basis + nonce);
                        if (hash.startsWith(ziel) && !gefunden.getAndSet(true)) {
                            ergebnis.set(nonce);
                            System.out.println("Gefunden von: " + Thread.currentThread().getName());
                            System.out.println("Nonce: " + nonce);
                            System.out.println("Hash:  " + hash);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    nonce += threadAnzahl;
                }
            });
            threads[t].start();
        }

        for (Thread t : threads) t.join();

        long ende = System.nanoTime();
        System.out.println("Zeit parallel: " + (ende - start) / 1_000_000 + " ms");
        System.out.println("Threads genutzt: " + threadAnzahl);
    }
}