package algorithms;

import metrics.PerformanceTracker;
import java.util.Objects;


public class SelectionSort {

    public static void sort(int[] arr, PerformanceTracker tracker, boolean bidirectional, boolean earlyExit) {
        Objects.requireNonNull(tracker, "PerformanceTracker cannot be null");
        if (arr == null) throw new IllegalArgumentException("arr == null");

        tracker.reset();
        tracker.startTimer();

        int n = arr.length;
        if (n <= 1) {
            tracker.stopTimer();
            return;
        }

        // early check: если массив уже отсортирован — экономим O(n) и выходим
        if (earlyExit) {
            boolean sorted = true;
            for (int i = 1; i < n; i++) {
                tracker.incrementComparisons();      // arr[i-1] <= arr[i] check
                tracker.addArrayAccesses(2);         // чтение arr[i-1], arr[i]
                if (arr[i - 1] > arr[i]) { sorted = false; break; }
            }
            if (sorted) {
                tracker.stopTimer();
                return;
            }
        }

        if (bidirectional) {
            int left = 0, right = n - 1;
            while (left < right) {
                int minIndex = left;
                int maxIndex = left;
                for (int j = left; j <= right; j++) {
                    // compare arr[j] with arr[minIndex]
                    tracker.incrementComparisons();
                    tracker.addArrayAccesses(2);
                    if (arr[j] < arr[minIndex]) minIndex = j;

                    // compare arr[j] with arr[maxIndex]
                    tracker.incrementComparisons();
                    tracker.addArrayAccesses(2);
                    if (arr[j] > arr[maxIndex]) maxIndex = j;
                }
                // Перенести min в left
                if (minIndex != left) {
                    swap(arr, minIndex, left, tracker);
                    // если max был в left, то он теперь в minIndex
                    if (maxIndex == left) maxIndex = minIndex;
                }
                // Перенести max в right
                if (maxIndex != right) {
                    swap(arr, maxIndex, right, tracker);
                }
                left++;
                right--;
            }
        } else {
            // обычный selection sort
            for (int i = 0; i < n - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < n; j++) {
                    tracker.incrementComparisons();    // compare arr[j] and arr[minIndex]
                    tracker.addArrayAccesses(2);
                    if (arr[j] < arr[minIndex]) minIndex = j;
                }
                if (minIndex != i) {
                    swap(arr, i, minIndex, tracker);
                }
            }
        }

        tracker.stopTimer();
    }

    private static void swap(int[] arr, int i, int j, PerformanceTracker t) {
        t.incrementSwaps();
        // чтение arr[i], чтение arr[j], запись arr[i], запись arr[j]
        t.addArrayAccesses(4);
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
