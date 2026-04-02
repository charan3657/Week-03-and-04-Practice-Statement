import java.util.Arrays;

public class problem6 {

    // Linear Search: check if exact threshold exists in unsorted array
    public static void linearSearch(int[] risks, int threshold) {
        int comparisons = 0;
        boolean found = false;
        for (int risk : risks) {
            comparisons++;
            if (risk == threshold) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Linear: threshold=" + threshold + " found (" + comparisons + " comparisons)");
        } else {
            System.out.println("Linear: threshold=" + threshold + " not found (" + comparisons + " comparisons)");
        }
    }   `

    // Binary Search: find floor (largest ≤ target) and ceiling (smallest ≥ target)
    public static void binaryFloorCeiling(int[] sortedRisks, int target) {
        int comparisonsFloor = 0;
        int comparisonsCeiling = 0;

        // Floor: largest value ≤ target
        int low = 0, high = sortedRisks.length - 1;
        int floor = Integer.MIN_VALUE;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisonsFloor++;
            if (sortedRisks[mid] == target) {
                floor = sortedRisks[mid];
                break;
            } else if (sortedRisks[mid] < target) {
                floor = sortedRisks[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Ceiling: smallest value ≥ target
        low = 0; high = sortedRisks.length - 1;
        int ceiling = Integer.MAX_VALUE;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisonsCeiling++;
            if (sortedRisks[mid] == target) {
                ceiling = sortedRisks[mid];
                break;
            } else if (sortedRisks[mid] > target) {
                ceiling = sortedRisks[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        String floorStr = (floor == Integer.MIN_VALUE) ? "None" : String.valueOf(floor);
        String ceilingStr = (ceiling == Integer.MAX_VALUE) ? "None" : String.valueOf(ceiling);
        System.out.println("Binary: floor(" + target + ")=" + floorStr + " (" + comparisonsFloor + " comparisons), "
                + "ceiling=" + ceilingStr + " (" + comparisonsCeiling + " comparisons)");
    }

    public static void main(String[] args) {
        int[] risksUnsorted = {50, 10, 100, 25};
        int[] risksSorted = risksUnsorted.clone();
        Arrays.sort(risksSorted);

        int threshold = 30;

        System.out.println("Unsorted Risks: " + Arrays.toString(risksUnsorted));
        System.out.println("Sorted Risks: " + Arrays.toString(risksSorted));

        // Linear search
        linearSearch(risksUnsorted, threshold);

        // Binary search for floor/ceiling
        binaryFloorCeiling(risksSorted, threshold);
    }
}