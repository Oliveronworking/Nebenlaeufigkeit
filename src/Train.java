public class Train implements Runnable {

    private final int zugNr;
    private final int ankunftszeit;
    private final int aufenthalt;
    private final RailwayStation bahnhof;
    private final long simulationsStart;

    public Train(int zugNr, int ankunftszeit, int aufenthalt,
                 RailwayStation bahnhof, long simulationsStart) {
        this.zugNr = zugNr;
        this.ankunftszeit = ankunftszeit;
        this.aufenthalt = aufenthalt;
        this.bahnhof = bahnhof;
        this.simulationsStart = simulationsStart;
    }

    @Override
    public void run() {
        try {
            long wartezeit = ankunftszeit * 1000L -
                    (System.currentTimeMillis() - simulationsStart);
            if (wartezeit > 0) Thread.sleep(wartezeit);

            long jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                    " wartet auf freies Gleis...");

            int gleis = bahnhof.einfahren("Zug " + zugNr);

            jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                    " EINGEFAHREN auf Gleis " + (gleis + 1) +
                    " | " + bahnhof.getBelegung());

            Thread.sleep(aufenthalt * 1000L);

            bahnhof.ausfahren(gleis, "Zug " + zugNr);

            jetztSek = (System.currentTimeMillis() - simulationsStart) / 1000;
            System.out.println("[t=" + jetztSek + "s] Zug " + zugNr +
                    " AUSGEFAHREN von Gleis " + (gleis + 1) +
                    " | " + bahnhof.getBelegung());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
