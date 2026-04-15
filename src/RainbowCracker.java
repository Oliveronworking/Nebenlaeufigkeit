import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class RainbowCracker {

    private final MiniRainbowTable rainbowTable;
    private final char[] alphabet;
    private final int laenge;

    public RainbowCracker(char[] alphabet, int laenge) throws Exception {
        this.alphabet = alphabet;
        this.laenge = laenge;
        System.out.println("Baue Rainbow Table auf...");
        long start = System.nanoTime();
        this.rainbowTable = new MiniRainbowTable(alphabet, laenge);
        long ende = System.nanoTime();
        System.out.println("Fertig in " + (ende - start) / 1_000_000 + " ms");
        System.out.println("Einträge: " + rainbowTable.getRainbowTable().size());
    }

    public void crack() throws Exception {
        // zufälliges Passwort aus dem Suchraum
        String passwort = zufälligesPasswort();
        String hash = MiniRainbowTable.sha256(passwort);
        System.out.println("Gesuchtes Passwort (geheim): " + passwort);
        System.out.println("Hash:                        " + hash);

        // in der Tabelle nachschlagen
        ConcurrentHashMap<String, String> table = rainbowTable.getRainbowTable();
        String gefunden = table.get(hash);

        if (gefunden != null) {
            System.out.println("Passwort geknackt: " + gefunden);
        } else {
            System.out.println("Nicht gefunden.");
        }
    }

    private String zufälligesPasswort() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < laenge; i++) {
            sb.append(alphabet[rnd.nextInt(alphabet.length)]);
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        char[] alphabet = "abc".toCharArray();
        int laenge = 3;

        System.out.println("Alphabet: " + new String(alphabet));
        System.out.println("Länge: " + laenge);
        System.out.println("Mögliche Passwörter: " + (int)Math.pow(alphabet.length, laenge));

        RainbowCracker cracker = new RainbowCracker(alphabet, laenge);
        cracker.crack();
    }
}