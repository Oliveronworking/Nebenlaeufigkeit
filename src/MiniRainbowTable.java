import java.security.MessageDigest;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MiniRainbowTable {

    private final ConcurrentHashMap<String, String> table = new ConcurrentHashMap<>();
    private final char[] alphabet;
    private final int laenge;

    public MiniRainbowTable(char[] alphabet, int laenge) throws Exception {
        this.alphabet = alphabet;
        this.laenge = laenge;
        aufbauen();
    }

    private void aufbauen() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(
                Runtime.getRuntime().availableProcessors()
        );
        // alle möglichen Passwörter generieren und als Task einreichen
        generatePasswords("", executor);
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.MINUTES);
    }

    private void generatePasswords(String current, ExecutorService executor) {
        if (current.length() == laenge) {
            final String passwort = current;
            executor.submit(() -> {
                try {
                    String hash = sha256(passwort);
                    table.put(hash, passwort);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            return;
        }
        for (char c : alphabet) {
            generatePasswords(current + c, executor);
        }
    }

    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public ConcurrentHashMap<String, String> getRainbowTable() {
        return table;
    }
}