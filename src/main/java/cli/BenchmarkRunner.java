package cli;

import algorithms.ShellSort;
import algorithms.ShellSort.GapScheme;
import metrics.PerformanceTracker;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) throws Exception {
        int n = parseIntArg(args, "--n", 10000);
        String dist = parseStrArg(args, "--dist", "random");
        String schemeStr = parseStrArg(args, "--gaps", "KNUTH");
        boolean swapInner = Boolean.parseBoolean(parseStrArg(args, "--swapInner", "true"));
        int trials = parseIntArg(args, "--trials", 5);
        String out = parseStrArg(args, "--out", "docs/performance-plots/results.csv");

        GapScheme scheme = GapScheme.valueOf(schemeStr.toUpperCase());
        ShellSort sorter = new ShellSort(scheme, swapInner);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(out, true))) {
            PerformanceTracker hdr = new PerformanceTracker();
            bw.write(hdr.toCsvHeader());
            bw.newLine();
            for (int t = 0; t < trials; t++) {
                int[] a = generateArray(n, dist);
                PerformanceTracker pt = sorter.sort(a);
                if (!isSorted(a)) throw new IllegalStateException("Array not sorted");

                bw.write(pt.toCsvRow("ShellSort", n, dist, scheme.name() + (swapInner ? "-SWAP" : "-SHIFT")));
                bw.newLine();
            }
        }

        System.out.println("Done. Wrote results to " + out);
    }

    private static int parseIntArg(String[] args, String key, int def) {
        for (int i = 0; i < args.length - 1; i++) if (args[i].equals(key)) return Integer.parseInt(args[i + 1]);
        return def;
    }

    private static String parseStrArg(String[] args, String key, String def) {
        for (int i = 0; i < args.length - 1; i++) if (args[i].equals(key)) return args[i + 1];
        return def;
    }

    private static int[] generateArray(int n, String dist) {
        Random rnd = new Random(42L + dist.hashCode());
        int[] a = new int[n];
        if ("sorted".equals(dist)) {
            for (int i = 0; i < n; i++) a[i] = i;
            return a;
        }
        if ("reversed".equals(dist)) {
            for (int i = 0; i < n; i++) a[i] = n - i;
            return a;
        }
        if ("nearly".equals(dist)) {
            for (int i = 0; i < n; i++) a[i] = i;
            int swaps = Math.max(1, n / 100);
            for (int s = 0; s < swaps; s++) {
                int i = rnd.nextInt(n), j = rnd.nextInt(n);
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
            return a;
        }
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt();
        return a;
    }

    private static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
        return true;
    }
}
