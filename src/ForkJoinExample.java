import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class ForkJoinExample {
    public static void main(String[] args) {
        List<Long> zahlen = LongStream.range(0, 1_000_000)
                .boxed()
                .collect(Collectors.toList());

        ForkJoinPool pool = new ForkJoinPool();
        long summe = pool.invoke(new QuadratSummeTask(zahlen, 0, zahlen.size()));
        System.out.println("Summe Fork/Join: " + summe);
    }
}

class QuadratSummeTask extends RecursiveTask<Long> {
    static final int SCHWELLENWERT = 10000;
    List<Long> zahlen;
    int von, bis;

    QuadratSummeTask(List<Long> zahlen, int von, int bis) {
        this.zahlen = zahlen;
        this.von = von;
        this.bis = bis;
    }

    @Override
    protected Long compute() {
        if (bis - von <= SCHWELLENWERT) {
            long summe = 0;
            for (int i = von; i < bis; i++) {
                summe += zahlen.get(i) * zahlen.get(i);
            }
            return summe;
        }

        int mitte = (von + bis) / 2;
        QuadratSummeTask links = new QuadratSummeTask(zahlen, von, mitte);
        QuadratSummeTask rechts = new QuadratSummeTask(zahlen, mitte, bis);
        links.fork();
        return rechts.compute() + links.join();
    }
}