package ru.lazer.profiling;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import ru.lazer.impl.BubbleSortIntV1;
import ru.lazer.optimized.BubbleSortIntV2;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(iterations = 5, time = 300, timeUnit = TimeUnit.MILLISECONDS)
@Measurement(iterations = 7, time = 300, timeUnit = TimeUnit.MILLISECONDS)
@Fork(value = 2)
@State(Scope.Thread)
public class BubbleSortJmhBenchmark {

    @Param({"512", "2048", "8192"})
    public int size;

    @Param({"RANDOM", "NEARLY_SORTED"})
    public Dataset dataset;

    private int[] base;

    private final BubbleSortIntV1 v1 = new BubbleSortIntV1();
    private final BubbleSortIntV2 v2 = new BubbleSortIntV2();

    public enum Dataset { RANDOM, NEARLY_SORTED }

    @Setup(Level.Trial)
    public void setup() {
        base = generate(size, dataset);
    }

    @Benchmark
    public void bubble_v1(Blackhole bh) {
        int[] a = base.clone();
        v1.sort(a);
        bh.consume(a[a.length - 1]);
    }

    @Benchmark
    public void bubble_v2(Blackhole bh) {
        int[] a = base.clone();
        v2.sort(a);
        bh.consume(a[a.length - 1]);
    }

    private static int[] generate(int n, Dataset type) {
        int[] a = new int[n];
        int x = 123456789;
        for (int i = 0; i < n; i++) {
            x = x * 1103515245 + 12345;
            a[i] = x;
        }

        if (type == Dataset.NEARLY_SORTED) {
            java.util.Arrays.sort(a);
            int swaps = Math.max(1, n / 100);
            int y = 987654321;
            for (int k = 0; k < swaps; k++) {
                y = y * 1664525 + 1013904223;
                int i = (y >>> 1) % n;
                y = y * 1664525 + 1013904223;
                int j = (y >>> 1) % n;
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
        }

        return a;
    }
}
