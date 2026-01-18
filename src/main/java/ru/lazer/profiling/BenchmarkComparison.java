package ru.lazer.profiling;

import ru.lazer.ArrayUtils;
import ru.lazer.impl.BubbleSortIntV1;
import ru.lazer.optimized.BubbleSortIntV2;

import java.util.Arrays;

public final class BenchmarkComparison {

    private static final int SIZE = 40_000;

    private static final int WARMUP = 3;
    private static final int ITERATIONS = 7;

    public static void main(String[] args) {
        System.out.println("Bubble Sort benchmark (System.nanoTime), Java " + System.getProperty("java.version"));
        System.out.println("size=" + SIZE + ", warmup=" + WARMUP + ", iterations=" + ITERATIONS);
        System.out.println("Note: это НЕ JMH. Числа годятся для сравнения внутри одной машины/запуска.");
        System.out.println();

        int[] random = DataGenerator.randomInts(SIZE, 1_000_000, 42L);
        int[] nearlySorted = DataGenerator.nearlySortedInts(SIZE, 1_000_000, 42L, 300);

        BubbleSortIntV1 v1 = new BubbleSortIntV1();
        BubbleSortIntV2 v2 = new BubbleSortIntV2();

        System.out.println("DATASET: random");
        runScenario(random, v1, v2);
        System.out.println();

        System.out.println("DATASET: nearly-sorted");
        runScenario(nearlySorted, v1, v2);
    }

    private static void runScenario(int[] base, BubbleSortIntV1 v1, BubbleSortIntV2 v2) {
        for (int i = 0; i < WARMUP; i++) {
            runOnce(base, v1);
            runOnce(base, v2);
        }

        long[] t1 = new long[ITERATIONS];
        long[] t2 = new long[ITERATIONS];

        for (int i = 0; i < ITERATIONS; i++) {
            t1[i] = runOnce(base, v1);
            t2[i] = runOnce(base, v2);
        }

        print("V1 baseline", t1);
        print("V2 optimized", t2);

        double avg1 = avgMs(t1);
        double avg2 = avgMs(t2);
        System.out.printf("Speedup (avg): %.2fx\n", avg1 / avg2);
    }

    private static long runOnce(int[] base, ru.lazer.IntSorter sorter) {
        int[] data = DataGenerator.copy(base);
        long start = System.nanoTime();
        sorter.sort(data);
        long took = System.nanoTime() - start;

        if (!ArrayUtils.isSorted(data)) {
            throw new IllegalStateException("not sorted");
        }
        return took;
    }

    private static void print(String name, long[] ns) {
        Arrays.sort(ns);
        double min = ns[0] / 1_000_000.0;
        double med = ns[ns.length / 2] / 1_000_000.0;
        double max = ns[ns.length - 1] / 1_000_000.0;
        double avg = avgMs(ns);
        System.out.printf("  %-12s min=%.2f ms  med=%.2f ms  avg=%.2f ms  max=%.2f ms\n", name, min, med, avg, max);
    }

    private static double avgMs(long[] ns) {
        long sum = 0;
        for (long v : ns) sum += v;
        return (sum / (double) ns.length) / 1_000_000.0;
    }
}
