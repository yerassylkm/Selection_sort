package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SelectionSortTest {

    @Test
    void testEmpty() {
        int[] a = {};
        PerformanceTracker t = new PerformanceTracker();
        SelectionSort.sort(a, t, false, true);
        assertArrayEquals(new int[]{}, a);
    }

    @Test
    void testSingleElement() {
        int[] a = {42};
        PerformanceTracker t = new PerformanceTracker();
        SelectionSort.sort(a, t, false, true);
        assertArrayEquals(new int[]{42}, a);
    }

    @Test
    void testAlreadySorted() {
        int[] a = {1,2,3,4,5};
        PerformanceTracker t = new PerformanceTracker();
        SelectionSort.sort(a, t, false, true);
        assertArrayEquals(new int[]{1,2,3,4,5}, a);
        // when earlyExit=true comparisons should be n-1 at least
        assertTrue(t.getComparisons() >= a.length - 1);
    }

    @Test
    void testReverseSorted() {
        int[] a = {5,4,3,2,1};
        PerformanceTracker t = new PerformanceTracker();
        SelectionSort.sort(a, t, false, false);
        assertArrayEquals(new int[]{1,2,3,4,5}, a);
    }

    @Test
    void testWithDuplicates() {
        int[] a = {3,1,2,1,3,2};
        PerformanceTracker t = new PerformanceTracker();
        SelectionSort.sort(a, t, true, true); // bidirectional + earlyExit
        assertArrayEquals(new int[]{1,1,2,2,3,3}, a);
    }
}
