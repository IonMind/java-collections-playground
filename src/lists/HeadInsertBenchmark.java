package lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Benchmark to compare middle-insert performance for ArrayList vs LinkedList.
 * Usage: MiddleInsertBenchmark.run(N, iterations)
 */
public class HeadInsertBenchmark {

    public static void run(int totalElements, int iterations) {
        System.out.println(
                "Running head-insert benchmark with totalElements=" + totalElements + ", iterations=" + iterations);

        // ArrayList
        long arrayTotal = 0;
        for (int it = 0; it < iterations; it++) {
            List<Integer> list = new ArrayList<>();
            long start = System.nanoTime();
            for (int i = 0; i < totalElements; i++) {
                list.add(0, i);
            }

            long end = System.nanoTime();
            long ms = (end - start) / 1_000_000;
            arrayTotal += ms;
            // help GC between iterations
            list = null;
            System.gc();
        }

        // LinkedList
        long linkedTotal = 0;
        for (int it = 0; it < iterations; it++) {
            List<Integer> list = new LinkedList<>();
            long start = System.nanoTime();
            for (int i = 0; i < totalElements; i++) {
                list.add(0, i);
            }
            long end = System.nanoTime();
            long ms = (end - start) / 1_000_000;
            linkedTotal += ms;
            list = null;
            System.gc();
        }

        System.out.println("Average ArrayList time: " + (arrayTotal / (double) iterations) + " ms");
        System.out.println("Average LinkedList time: " + (linkedTotal / (double) iterations) + " ms");
    }
}
