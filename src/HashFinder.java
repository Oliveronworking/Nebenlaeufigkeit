import java.security.MessageDigest;

public class HashFinder {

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
        String ziel = "0000"; // Hash muss mit 4 Nullen beginnen
        int nonce = 0;

        long start = System.nanoTime();

        while (true) {
            String eingabe = basis + nonce;
            String hash = sha256(eingabe);
            if (hash.startsWith(ziel)) {
                long ende = System.nanoTime();
                System.out.println("Gefunden!");
                System.out.println("Eingabe: " + eingabe);
                System.out.println("Hash:    " + hash);
                System.out.println("Nonce:   " + nonce);
                System.out.println("Zeit:    " + (ende - start) / 1_000_000 + " ms");
                break;
            }
            nonce++;
        }
    }
}