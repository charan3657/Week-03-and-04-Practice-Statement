import java.util.Arrays;

public class problem5 {

    // Linear Search: first occurrence
    public static int linearFirst(String[] logs, String target) {
        int comparisons = 0;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) {
                System.out.println("Linear First '" + target + "' found at index " + i + " (" + comparisons + " comparisons)");
                return i;
            }
        }
        System.out.println("Linear First '" + target + "' not found (" + comparisons + " comparisons)");
        return -1;
    }

    // Linear Search: last occurrence
    public static int linearLast(String[] logs, String target) {
        int comparisons = 0;
        int lastIndex = -1;
        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].equals(target)) lastIndex = i;
        }
        if (lastIndex != -1) {
            System.out.println("Linear Last '" + target + "' found at index " + lastIndex + " (" + comparisons + " comparisons)");
        } else {
            System.out.println("Linear Last '" + target + "' not found (" + comparisons + " comparisons)");
        }
        return lastIndex;
    }

    // Binary Search: exact match (returns first occurrence)
    public static int binarySearchFirst(String[] sortedLogs, String target) {
        int comparisons = 0;
        int low = 0, high = sortedLogs.length - 1;
        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;
            int cmp = sortedLogs[mid].compareTo(target);
            if (cmp == 0) {
                result = mid;
                high = mid - 1; // continue search left for first occurrence
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (result != -1) {
            System.out.println("Binary Search First '" + target + "' at index " + result + " (" + comparisons + " comparisons)");
        } else {
            System.out.println("Binary Search '" + target + "' not found (" + comparisons + " comparisons)");
        }
        return result;
    }

    // Binary Search: count occurrences
    public static int binaryCount(String[] sortedLogs, String target) {
        int first = binarySearchFirst(sortedLogs, target);
        if (first == -1) return 0;

        int last = first;
        // Find last occurrence
        int low = first, high = sortedLogs.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sortedLogs[mid].equals(target)) {
                last = mid;
                low = mid + 1;
            } else if (sortedLogs[mid].compareTo(target) > 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        int count = last - first + 1;
        System.out.println("Binary Search Count for '" + target + "': " + count);
        return count;
    }

    public static void main(String[] args) {
        String[] logs = {"accB", "accA", "accB", "accC", "accB", "accD"};

        System.out.println("Original Logs: " + Arrays.toString(logs));

        // Linear Search
        linearFirst(logs, "accB");
        linearLast(logs, "accB");

        // Binary Search requires sorted array
        String[] sortedLogs = logs.clone();
        Arrays.sort(sortedLogs);
        System.out.println("Sorted Logs: " + Arrays.toString(sortedLogs));

        binarySearchFirst(sortedLogs, "accB");
        binaryCount(sortedLogs, "accB");
    }
}