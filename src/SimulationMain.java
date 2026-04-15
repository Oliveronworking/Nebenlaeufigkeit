public class SimulationMain {
    public static void main(String[] args) throws InterruptedException {
        RailwayStation bahnhof = new RailwayStation(3); // 3 Gleise
        long start = System.currentTimeMillis();

        Thread[] züge = {
                new Thread(new Train(1, 0, 4, bahnhof, start)),
                new Thread(new Train(2, 1, 5, bahnhof, start)),
                new Thread(new Train(3, 2, 3, bahnhof, start)),
                new Thread(new Train(4, 2, 2, bahnhof, start)),
                new Thread(new Train(5, 3, 4, bahnhof, start)),
        };

        for (Thread t : züge) t.start();
        for (Thread t : züge) t.join();

        System.out.println("Alle Züge haben den Bahnhof verlassen.");
    }
}