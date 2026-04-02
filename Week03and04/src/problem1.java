import java.util.ArrayList;
import java.util.List;

// Transaction class
class Transaction {
    String id;
    double fee;
    String timestamp; // format HH:MM

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class problem1 {

    // Bubble Sort: sort by fee ascending
    public static void bubbleSort(List<Transaction> transactions) {
        int n = transactions.size();
        boolean swapped;
        int passes = 0;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    // Swap
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break; // early termination
        }

        System.out.println("BubbleSort (fees): " + transactions);
        System.out.println("Passes: " + passes + ", Swaps: " + swaps);
    }

    // Insertion Sort: sort by fee, then timestamp (stable)
    public static void insertionSort(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;
            while (j >= 0 && (transactions.get(j).fee > key.fee
                    || (transactions.get(j).fee == key.fee
                    && transactions.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                transactions.set(j + 1, transactions.get(j));
                j--;
            }
            transactions.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + transactions);
    }

    // Detect high-fee outliers (> $50)
    public static void detectHighFee(List<Transaction> transactions) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > 50.0) outliers.add(t);
        }
        System.out.println("High-fee outliers: " + (outliers.isEmpty() ? "none" : outliers));
    }

    public static void main(String[] args) {
        List<Transaction> smallBatch = new ArrayList<>();
        smallBatch.add(new Transaction("id1", 10.5, "10:00"));
        smallBatch.add(new Transaction("id2", 25.0, "09:30"));
        smallBatch.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("=== Small Batch Bubble Sort ===");
        bubbleSort(new ArrayList<>(smallBatch));
        detectHighFee(smallBatch);

        List<Transaction> mediumBatch = new ArrayList<>();
        mediumBatch.add(new Transaction("id1", 10.5, "10:00"));
        mediumBatch.add(new Transaction("id2", 25.0, "09:30"));
        mediumBatch.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("\n=== Medium Batch Insertion Sort ===");
        insertionSort(new ArrayList<>(mediumBatch));
        detectHighFee(mediumBatch);
    }
}