package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Random;


public class BenchmarkRunner {
    public static void main(String[] args) throws Exception {
        int[] sizes = {100, 1000, 10_000};
        boolean include100k = false;
        for (String a : args) if ("--include-100k".equals(a)) include100k = true;
        if (include100k) sizes = new int[]{100, 1000, 10_000, 100_000};

        boolean bidirectional = false;
        boolean earlyExit = true;

        String[] types = {"random", "sorted", "reverse", "nearly-sorted"};

        try (PrintWriter out = new PrintWriter(new FileWriter("docs/perf-results.csv"))) {
            out.println("size,type,bidirectional,earlyExit,run,comparisons,swaps,arrayAccesses,timeMs");
            Random rnd = new Random(12345);
            for (int size : sizes) {
                for (String type : types) {
                    for (int run = 1; run <= 3; run++) {
                        int[] a = generateArray(size, type, rnd);
                        PerformanceTracker t = new PerformanceTracker();
                        SelectionSort.sort(a, t, bidirectional, earlyExit);
                        out.printf("%d,%s,%b,%b,%d,%s\n",
                                size, type, bidirectional, earlyExit, run, t.toCsvRow());
                        out.flush();
                        System.out.printf("Done size=%d type=%s run=%d -> %s%n", size, type, run, t);
                    }
                }
            }
        }
        System.out.println("Results written to docs/perf-results.csv");
    }

    private static int[] generateArray(int n, String type, Random rnd) {
        int[] a = new int[n];
        switch (type) {
            case "random":
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt(n * 2);
                break;
            case "sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                break;
            case "reverse":
                for (int i = 0; i < n; i++) a[i] = n - i;
                break;
            case "nearly-sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                // сделаем несколько случайных обменов (1% элементов)
                int swaps = Math.max(1, n / 100);
                for (int s = 0; s < swaps; s++) {
                    int i = rnd.nextInt(n), j = rnd.nextInt(n);
                    int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
                }
                break;
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
        return a;
    }
}
