package ru.lazer;

import ru.lazer.impl.BubbleSortIntV1;
import ru.lazer.optimized.BubbleSortIntV2;

public class Main {
    public static void main(String[] args) {
        int[] data = {5, 1, 4, 2, 8, 0, 2};

        IntSorter v1 = new BubbleSortIntV1();
        IntSorter v2 = new BubbleSortIntV2();

        int[] a = ArrayUtils.copy(data);
        int[] b = ArrayUtils.copy(data);

        v1.sort(a);
        v2.sort(b);

        System.out.println("V1 sorted: " + ArrayUtils.isSorted(a));
        System.out.println("V2 sorted: " + ArrayUtils.isSorted(b));
    }
}
