package ru.lazer;

import org.junit.jupiter.api.Test;
import ru.lazer.impl.BubbleSortIntV1;
import ru.lazer.optimized.BubbleSortIntV2;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortTest {

    @Test
    void v1_matchesArraysSort() {
        Random r = new Random(42);
        int[] a = new int[5_000];
        for (int i = 0; i < a.length; i++) a[i] = r.nextInt(1_000_000);

        int[] expected = Arrays.copyOf(a, a.length);
        Arrays.sort(expected);

        new BubbleSortIntV1().sort(a);
        assertArrayEquals(expected, a);
        assertTrue(ArrayUtils.isSorted(a));
    }

    @Test
    void v2_matchesArraysSort() {
        Random r = new Random(43);
        int[] a = new int[5_000];
        for (int i = 0; i < a.length; i++) a[i] = r.nextInt(1_000_000);

        int[] expected = Arrays.copyOf(a, a.length);
        Arrays.sort(expected);

        new BubbleSortIntV2().sort(a);
        assertArrayEquals(expected, a);
        assertTrue(ArrayUtils.isSorted(a));
    }

    @Test
    void v2_fastPath_onSortedInput() {
        int[] a = new int[10_000];
        for (int i = 0; i < a.length; i++) a[i] = i;

        new BubbleSortIntV2().sort(a);
        assertTrue(ArrayUtils.isSorted(a));
    }
}
