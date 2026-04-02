import java.util.Arrays;

// Asset class
class Asset {
    String name;
    double returnRate;  // in percent, e.g., 12.5
    double volatility;  // risk measure

    public Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return name + ":" + returnRate + "%(" + volatility + ")";
    }
}

public class problem4 {

    // Merge Sort ascending by returnRate (stable)
    public static void mergeSort(Asset[] assets) {
        if (assets.length <= 1) return;
        Asset[] temp = new Asset[assets.length];
        mergeSortHelper(assets, 0, assets.length - 1, temp);
    }

    private static void mergeSortHelper(Asset[] assets, int left, int right, Asset[] temp) {
        if (left >= right) return;

        int mid = left + (right - left) / 2;
        mergeSortHelper(assets, left, mid, temp);
        mergeSortHelper(assets, mid + 1, right, temp);
        merge(assets, left, mid, right, temp);
    }

    private static void merge(Asset[] assets, int left, int mid, int right, Asset[] temp) {
        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (assets[i].returnRate <= assets[j].returnRate) {
                temp[k++] = assets[i++];
            } else {
                temp[k++] = assets[j++];
            }
        }

        while (i <= mid) temp[k++] = assets[i++];
        while (j <= right) temp[k++] = assets[j++];

        for (i = left; i <= right; i++) assets[i] = temp[i];
    }

    // Quick Sort descending by returnRate, ascending by volatility
    public static void quickSort(Asset[] assets) {
        quickSortHelper(assets, 0, assets.length - 1);
    }

    private static void quickSortHelper(Asset[] assets, int low, int high) {
        if (low < high) {
            int pivotIndex = medianOfThreePartition(assets, low, high);
            quickSortHelper(assets, low, pivotIndex - 1);
            quickSortHelper(assets, pivotIndex + 1, high);
        }
    }

    private static int medianOfThreePartition(Asset[] assets, int low, int high) {
        int mid = low + (high - low) / 2;

        // Median-of-three pivot selection
        Asset pivot = medianOfThree(assets[low], assets[mid], assets[high]);

        // Swap pivot to end
        int pivotIndex = high;
        if (pivot == assets[low]) {
            swap(assets, low, high);
        } else if (pivot == assets[mid]) {
            swap(assets, mid, high);
        }
        // Lomuto partition
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compareAssets(assets[j], assets[high]) > 0) { // descending returnRate, then ascending volatility
                i++;
                swap(assets, i, j);
            }
        }
        swap(assets, i + 1, high);
        return i + 1;
    }

    private static Asset medianOfThree(Asset a, Asset b, Asset c) {
        if ((a.returnRate <= b.returnRate && b.returnRate <= c.returnRate) ||
                (c.returnRate <= b.returnRate && b.returnRate <= a.returnRate)) return b;
        if ((b.returnRate <= a.returnRate && a.returnRate <= c.returnRate) ||
                (c.returnRate <= a.returnRate && a.returnRate <= b.returnRate)) return a;
        return c;
    }

    private static int compareAssets(Asset a, Asset b) {
        if (a.returnRate != b.returnRate) return Double.compare(a.returnRate, b.returnRate);
        return Double.compare(b.volatility, a.volatility); // ascending volatility in Quick sort descending main
    }

    private static void swap(Asset[] arr, int i, int j) {
        Asset temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Asset[] assets = {
                new Asset("AAPL", 12.0, 0.3),
                new Asset("TSLA", 8.0, 0.7),
                new Asset("GOOG", 15.0, 0.25)
        };

        System.out.println("Original Assets: " + Arrays.toString(assets));

        // Merge Sort ascending
        Asset[] mergeAssets = assets.clone();
        mergeSort(mergeAssets);
        System.out.println("Merge Sort ascending: " + Arrays.toString(mergeAssets));

        // Quick Sort descending + volatility ascending
        Asset[] quickAssets = assets.clone();
        quickSort(quickAssets);
        System.out.println("Quick Sort descending: " + Arrays.toString(quickAssets));
    }
}
