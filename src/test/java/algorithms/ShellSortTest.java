package algorithms;

import algorithms.ShellSort.GapScheme;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

public class ShellSortTest {
    @Test
    void testEmpty() {
        int[] a = {};
        new ShellSort(GapScheme.KNUTH).sort(a);
        assertTrue(isSorted(a));
    }

    @Test
    void testSingle() {
        int[] a = {7};
        new ShellSort(GapScheme.KNUTH).sort(a);
        assertTrue(isSorted(a));
    }

    @Test
    void testDuplicates() {
        int[] a = {5, 5, 5, 5, 5};
        new ShellSort(GapScheme.SEDGEWICK).sort(a);
        assertTrue(isSorted(a));
    }

    @Test
    void testRandom() {
        int n = 10000;
        int[] a = new Random(123).ints(n).toArray();
        new ShellSort(GapScheme.KNUTH).sort(a);
        assertTrue(isSorted(a));
    }

    private static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
        return true;
    }
}