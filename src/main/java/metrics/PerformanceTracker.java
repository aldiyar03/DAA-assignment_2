package metrics;

public class PerformanceTracker {
    private long comparisons;
    private long swaps;
    private long arrayAccesses;
    private long memoryAllocations;
    private long startNs;
    private long endNs;

    public void start() {
        startNs = System.nanoTime();
    }

    public void stop() {
        endNs = System.nanoTime();
    }

    public void incComparisons(long c) {
        comparisons += c;
    }

    public void incSwaps(long s) {
        swaps += s;
    }

    public void incArrayAccesses(long a) {
        arrayAccesses += a;
    }

    public void incMemoryAllocations(long m) {
        memoryAllocations += m;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getArrayAccesses() {
        return arrayAccesses;
    }

    public long getMemoryAllocations() {
        return memoryAllocations;
    }

    public long getElapsedMicros() {
        return (endNs - startNs) / 1000L;
    }

    public String toCsvHeader() {
        return "algo,n,distribution,gaps,elapsed_us,comparisons,swaps,array_accesses,allocations";
    }

    public String toCsvRow(String algo, int n, String distribution, String gaps) {
        return String.join(",", algo, Integer.toString(n), distribution, gaps, Long.toString(getElapsedMicros()), Long.toString(comparisons), Long.toString(swaps), Long.toString(arrayAccesses), Long.toString(memoryAllocations));
    }
}