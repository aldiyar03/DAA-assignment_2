package algorithms;

import metrics.PerformanceTracker;

import java.util.Arrays;

public class ShellSort {
    public enum GapScheme {SHELL, KNUTH, SEDGEWICK}

    private final GapScheme scheme;
    private final boolean useSwapInnerLoop;

    public ShellSort(GapScheme s) {
        this(s, true);
    }

    public ShellSort(GapScheme s, boolean u) {
        scheme = s;
        useSwapInnerLoop = u;
    }

    public PerformanceTracker sort(int[] a) {
        PerformanceTracker pt = new PerformanceTracker();
        pt.start();
        int n = a.length;
        int[] gaps = buildGaps(n, scheme);
        for (int gap : gaps) {
            for (int i = gap; i < n; i++) {
                int j = i;
                if (useSwapInnerLoop) {
                    while (j >= gap && a[j - gap] > a[j]) {
                        int tmp = a[j];
                        a[j] = a[j - gap];
                        a[j - gap] = tmp;
                        j -= gap;
                    }
                } else {
                    int temp = a[j];
                    while (j >= gap && a[j - gap] > temp) {
                        a[j] = a[j - gap];
                        j -= gap;
                    }
                    a[j] = temp;
                }
            }
        }
        pt.stop();
        return pt;
    }

    public static int[] buildGaps(int n, GapScheme scheme) {
        switch (scheme) {
            case SHELL:
                return gapsShell(n);
            case KNUTH:
                return gapsKnuth(n);
            case SEDGEWICK:
                return gapsSedgewick(n);
            default:
                return new int[]{1};
        }
    }

    private static int[] gapsShell(int n) {
        int g = n / 2;
        int[] tmp = new int[64];
        int k = 0;
        while (g >= 1) {
            tmp[k++] = g;
            g /= 2;
        }
        return Arrays.copyOf(tmp, k);
    }

    private static int[] gapsKnuth(int n) {
        int h = 1, c = 0;
        int[] tmp = new int[64];
        while (h < n) {
            tmp[c++] = h;
            h = 3 * h + 1;
        }
        int[] res = new int[c];
        for (int i = 0; i < c; i++) res[i] = tmp[c - 1 - i];
        if (res[res.length - 1] != 1) {
            res = Arrays.copyOf(res, res.length + 1);
            res[res.length - 1] = 1;
        }
        return res;
    }

    private static int[] gapsSedgewick(int n) {
        int[] tmp = new int[128];
        int c = 0;
        for (int k = 0; ; k++) {
            long a = (long) (Math.pow(4, k) * 9 - Math.pow(2, k) * 9 + 1);
            long b = (long) (Math.pow(2, k + 2) * (Math.pow(2, k + 2) - 3) + 1);
            long h = Math.min(a, b);
            if (h >= n) break;
            if (c >= tmp.length) tmp = Arrays.copyOf(tmp, tmp.length * 2);
            tmp[c++] = (int) h;
        }
        int[] res = new int[c];
        for (int i = 0; i < c; i++) res[i] = tmp[c - 1 - i];
        if (res.length == 0 || res[res.length - 1] != 1) {
            res = Arrays.copyOf(res, res.length + 1);
            res[res.length - 1] = 1;
        }
        return res;
    }
}