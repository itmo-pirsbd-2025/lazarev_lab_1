package ru.lazer.profiling;

import java.util.Random;

/**
 * Генератор входных данных для профилирования/бенчмарка.
 */
public final class DataGenerator {
    private DataGenerator() {}

    public static int[] randomInts(int size, int bound, long seed) {
        Random r = new Random(seed);
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = r.nextInt(bound);
        }
        return data;
    }

    /**
     * Почти отсортированный массив: сначала полностью сортированный (0..size-1),
     * затем делаем несколько случайных swap'ов.
     */
    public static int[] nearlySortedInts(int size, int bound, long seed, int swaps) {
        int[] data = new int[size];
        // детерминированно создаём упорядоченный набор значений в диапазоне [0, bound)
        for (int i = 0; i < size; i++) {
            data[i] = (int) ((long) i * bound / Math.max(1, size));
        }

        Random r = new Random(seed);
        for (int s = 0; s < swaps; s++) {
            int i = r.nextInt(size);
            int j = r.nextInt(size);
            int tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
        }
        return data;
    }

    public static int[] copy(int[] data) {
        int[] c = new int[data.length];
        System.arraycopy(data, 0, c, 0, data.length);
        return c;
    }
}
