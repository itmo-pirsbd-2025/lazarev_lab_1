package ru.lazer.profiling;

import ru.lazer.ArrayUtils;
import ru.lazer.impl.BubbleSortIntV1;

public final class ProfilingV1 {

    private static final int SIZE = 40_000;

    public static void main(String[] args) {
        int[] data = DataGenerator.randomInts(SIZE, 1_000_000, 42L);

        BubbleSortIntV1 sorter = new BubbleSortIntV1();

        long start = System.nanoTime();
        sorter.sort(data);
        long tookNs = System.nanoTime() - start;

        System.out.println("V1 (bubble baseline) done. Sorted=" + ArrayUtils.isSorted(data));
        System.out.printf("Time: %.2f ms%n", tookNs / 1_000_000.0);
    }
}
