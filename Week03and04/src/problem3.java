import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Trade class
class Trade {
    String id;
    int volume;

    public Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    @Override
    public String toString() {
        return id + ":" + volume;
    }
}

public class problem3 {

    // Merge Sort: ascending (stable)
    public static void mergeSort(Trade[] trades) {
        if (trades.length <= 1) return;
        Trade[] temp = new Trade[trades.length];
        mergeSortHelper(trades, 0, trades.length - 1, temp);
    }

    private static void mergeSortHelper(Trade[] trades, int left, int right, Trade[] temp) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;
        mergeSortHelper(trades, left, mid, temp);
        mergeSortHelper(trades, mid + 1, right, temp);
        merge(trades, left, mid, right, temp);
    }

    private static void merge(Trade[] trades, int left, int mid, int right, Trade[] temp) {
        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (trades[i].volume <= trades[j].volume) {
                temp[k++] = trades[i++];
            } else {
                temp[k++] = trades[j++];
            }
        }
        while (i <= mid) temp[k++] = trades[i++];
        while (j <= right) temp[k++] = trades[j++];

        for (i = left; i <= right; i++) trades[i] = temp[i];
    }

    // Quick Sort: descending (in-place)
    public static void quickSort(Trade[] trades) {
        quickSortHelper(trades, 0, trades.length - 1);
    }

    private static void quickSortHelper(Trade[] trades, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(trades, low, high);
            quickSortHelper(trades, low, pivotIndex - 1);
            quickSortHelper(trades, pivotIndex + 1, high);
        }
    }

    private static int partition(Trade[] trades, int low, int high) {
        Trade pivot = trades[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (trades[j].volume >= pivot.volume) { // Descending
                i++;
                Trade temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;
        return i + 1;
    }

    // Merge two sorted lists (ascending)
    public static List<Trade> mergeTwoSortedLists(List<Trade> list1, List<Trade> list2) {
        List<Trade> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {
            if (list1.get(i).volume <= list2.get(j).volume) {
                merged.add(list1.get(i++));
            } else {
                merged.add(list2.get(j++));
            }
        }
        while (i < list1.size()) merged.add(list1.get(i++));
        while (j < list2.size()) merged.add(list2.get(j++));
        return merged;
    }

    // Compute total volume
    public static int totalVolume(List<Trade> trades) {
        int sum = 0;
        for (Trade t : trades) sum += t.volume;
        return sum;
    }

    public static void main(String[] args) {
        Trade[] trades = {
                new Trade("trade3", 500),
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        };

        System.out.println("Original trades: " + Arrays.toString(trades));

        // MergeSort ascending
        Trade[] mergeTrades = trades.clone();
        mergeSort(mergeTrades);
        System.out.println("MergeSort ascending: " + Arrays.toString(mergeTrades));

        // QuickSort descending
        Trade[] quickTrades = trades.clone();
        quickSort(quickTrades);
        System.out.println("QuickSort descending: " + Arrays.toString(quickTrades));

        // Merge morning & afternoon sessions
        List<Trade> morning = Arrays.asList(
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        );
        List<Trade> afternoon = Arrays.asList(
                new Trade("trade3", 500)
        );
        List<Trade> merged = mergeTwoSortedLists(morning, afternoon);
        System.out.println("Merged sessions ascending: " + merged);

        // Total volume
        System.out.println("Total volume: " + totalVolume(merged));
    }
}