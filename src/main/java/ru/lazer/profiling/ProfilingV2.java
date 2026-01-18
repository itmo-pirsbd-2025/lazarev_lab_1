package ru.lazer.profiling;

import ru.lazer.ArrayUtils;
import ru.lazer.optimized.BubbleSortIntV2;

public final class ProfilingV2 {

    private static final int SIZE = 40_000;

    public static void main(String[] args) {
        int[] data = DataGenerator.randomInts(SIZE, 1_000_000, 42L);

        BubbleSortIntV2 sorter = new BubbleSortIntV2();

        long start = System.nanoTime();
        sorter.sort(data);
        long tookNs = System.nanoTime() - start;

        System.out.println("V2 (bubble optimized) done. Sorted=" + ArrayUtils.isSorted(data));
        System.out.printf("Time: %.2f ms%n", tookNs / 1_000_000.0);
    }
}
