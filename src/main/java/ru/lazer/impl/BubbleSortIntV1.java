package ru.lazer.impl;

import ru.lazer.IntSorter;

public final class BubbleSortIntV1 implements IntSorter {

    @Override
    public void sort(int[] a) {
        if (a == null || a.length < 2) return;

        final int n = a.length;
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1; i++) {
                if (a[i] > a[i + 1]) {
                    int tmp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = tmp;
                }
            }
        }
    }
}
