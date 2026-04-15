import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        List<Long> zahlen = LongStream.range(0, 1_000_000)
                .boxed()
                .collect(Collectors.toList());

        long start1 = System.nanoTime();
        long summeSequentiell = zahlen.stream()
                .mapToLong(n -> n * n)
                .sum();
        long ende1 = System.nanoTime();

        long start2 = System.nanoTime();
        long summeParallel = zahlen.parallelStream()
                .mapToLong(n -> n * n)
                .sum();
        long ende2 = System.nanoTime();

        System.out.println("Summe sequentiell: " + summeSequentiell);
        System.out.println("Zeit sequentiell: " + (ende1 - start1) / 1_000_000 + " ms");
        System.out.println("Summe parallel: " + summeParallel);
        System.out.println("Zeit parallel: " + (ende2 - start2) / 1_000_000 + " ms");
    }
}