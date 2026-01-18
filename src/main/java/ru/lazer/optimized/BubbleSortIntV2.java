package ru.lazer.optimized;

import ru.lazer.IntSorter;

public final class BubbleSortIntV2 implements IntSorter {

    @Override
    public void sort(int[] a) {
        if (a == null || a.length < 2) return;

        int n = a.length;
        while (n > 1) {
            int newN = 0;

            for (int i = 0; i < n - 1; i++) {
                int ai = a[i];
                int aj = a[i + 1];
                if (ai > aj) {
                    a[i] = aj;
                    a[i + 1] = ai;
                    newN = i + 1;
                }
            }

            if (newN == 0) return;
            n = newN;
        }
    }
}
