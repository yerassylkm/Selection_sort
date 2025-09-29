    package metrics;

    public class PerformanceTracker {
        private long comparisons;
        private long swaps;
        private long arrayAccesses;
        private long startNs;
        private long endNs;

        public PerformanceTracker() { reset(); }

        public void reset() {
            comparisons = 0;
            swaps = 0;
            arrayAccesses = 0;
            startNs = 0;
            endNs = 0;
        }

        public void startTimer() { startNs = System.nanoTime(); }
        public void stopTimer() { endNs = System.nanoTime(); }

        public long elapsedMillis() {
            long end = (endNs == 0) ? System.nanoTime() : endNs;
            if (startNs == 0) return 0;
            return (end - startNs) / 1_000_000;
        }

        public void incrementComparisons() { comparisons++; }
        public void incrementComparisons(long delta) { comparisons += delta; }

        public void incrementSwaps() { swaps++; }
        public void addArrayAccesses(long delta) { arrayAccesses += delta; }

        public long getComparisons() { return comparisons; }
        public long getSwaps() { return swaps; }
        public long getArrayAccesses() { return arrayAccesses; }

        public String toCsvRow() {
            return comparisons + "," + swaps + "," + arrayAccesses + "," + elapsedMillis();
        }

        @Override
        public String toString() {
            return "comparisons=" + comparisons +
                    ", swaps=" + swaps +
                    ", arrayAccesses=" + arrayAccesses +
                    ", time(ms)=" + elapsedMillis();
        }
    }
