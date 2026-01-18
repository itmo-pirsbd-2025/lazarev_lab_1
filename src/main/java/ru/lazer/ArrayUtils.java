package ru.lazer;

import java.util.Arrays;

public final class ArrayUtils {
    private ArrayUtils() {}

    public static int[] copy(int[] src) {
        return Arrays.copyOf(src, src.length);
    }

    public static Integer[] boxedCopy(int[] src) {
        Integer[] out = new Integer[src.length];
        for (int i = 0; i < src.length; i++) {
            out[i] = src[i];
        }
        return out;
    }

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    public static <T extends Comparable<? super T>> boolean isSorted(T[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].compareTo(a[i]) > 0) return false;
        }
        return true;
    }
}
