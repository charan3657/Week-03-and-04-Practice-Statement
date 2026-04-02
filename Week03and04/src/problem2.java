import java.util.ArrayList;
import java.util.List;

// Client class
class Client {
    String id;
    int riskScore;
    double accountBalance;

    public Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return id + "(" + riskScore + ")";
    }
}

public class problem2 {

    // Bubble Sort: riskScore ascending
    public static void bubbleSort(List<Client> clients) {
        int n = clients.size();
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (clients.get(j).riskScore > clients.get(j + 1).riskScore) {
                    // Swap
                    Client temp = clients.get(j);
                    clients.set(j, clients.get(j + 1));
                    clients.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                    System.out.println("Swap: " + clients);
                }
            }
            if (!swapped) break; // Early termination
        }
        System.out.println("BubbleSort (asc riskScore) result: " + clients);
        System.out.println("Total swaps: " + swaps);
    }

    // Insertion Sort: riskScore DESC, then accountBalance ASC
    public static void insertionSort(List<Client> clients) {
        int n = clients.size();
        for (int i = 1; i < n; i++) {
            Client key = clients.get(i);
            int j = i - 1;

            while (j >= 0 && (clients.get(j).riskScore < key.riskScore ||
                    (clients.get(j).riskScore == key.riskScore &&
                            clients.get(j).accountBalance > key.accountBalance))) {
                clients.set(j + 1, clients.get(j));
                j--;
            }
            clients.set(j + 1, key);
        }
        System.out.println("InsertionSort (riskScore DESC + balance ASC) result: " + clients);
    }

    // Get top N highest-risk clients
    public static List<Client> getTopRisks(List<Client> clients, int topN) {
        List<Client> topClients = new ArrayList<>();
        for (int i = 0; i < Math.min(topN, clients.size()); i++) {
            topClients.add(clients.get(i));
        }
        return topClients;
    }

    public static void main(String[] args) {
        List<Client> batch = new ArrayList<>();
        batch.add(new Client("clientC", 80, 5000));
        batch.add(new Client("clientA", 20, 10000));
        batch.add(new Client("clientB", 50, 2000));

        System.out.println("=== Bubble Sort (asc riskScore) ===");
        bubbleSort(new ArrayList<>(batch));

        System.out.println("\n=== Insertion Sort (desc riskScore + balance) ===");
        insertionSort(new ArrayList<>(batch));

        List<Client> topRisks = getTopRisks(batch, 3);
        System.out.println("\nTop 3 highest-risk clients: " + topRisks);
    }
}
