import java.util.concurrent.Semaphore;

public class RailwayStation {

    private final int gleisAnzahl;
    private final Semaphore[] gleise;
    private final String[] belegung;

    public RailwayStation(int gleisAnzahl) {
        this.gleisAnzahl = gleisAnzahl;
        this.gleise = new Semaphore[gleisAnzahl];
        this.belegung = new String[gleisAnzahl];
        for (int i = 0; i < gleisAnzahl; i++) {
            gleise[i] = new Semaphore(1);
            belegung[i] = "frei";
        }
    }


    public int einfahren(String zugName) throws InterruptedException {
        while (true) {
            for (int i = 0; i < gleisAnzahl; i++) {
                if (gleise[i].tryAcquire()) {
                    synchronized (belegung) {
                        belegung[i] = zugName;
                    }
                    return i;
                }
            }
            Thread.sleep(100);
        }
    }

    public void ausfahren(int gleisNr, String zugName) {
        synchronized (belegung) {
            belegung[gleisNr] = "frei";
        }
        gleise[gleisNr].release();
    }

    public synchronized String getBelegung() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < gleisAnzahl; i++) {
            sb.append("Gleis ").append(i + 1).append(": ").append(belegung[i]);
            if (i < gleisAnzahl - 1) sb.append(" | ");
        }
        sb.append("]");
        return sb.toString();
    }
}