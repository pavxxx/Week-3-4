import java.util.*;

public class Week_3_and_4 {

    // ================= LINEAR SEARCH =================
    public static void linearSearch(String[] arr, String target) {
        int first = -1, last = -1;
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("Linear Search:");
        System.out.println("First Occurrence: " + first);
        System.out.println("Last Occurrence: " + last);
        System.out.println("Comparisons: " + comparisons);
    }

    // ================= BINARY SEARCH =================
    public static void binarySearch(String[] arr, String target) {
        int comparisons = 0;

        int first = findFirst(arr, target);
        int last = findLast(arr, target);

        comparisons += comparisonCount;

        if (first == -1) {
            System.out.println("\nBinary Search: Not Found");
        } else {
            int count = last - first + 1;

            System.out.println("\nBinary Search:");
            System.out.println("Found at index: " + first);
            System.out.println("Total Occurrences: " + count);
            System.out.println("Comparisons: " + comparisons);
        }
    }

    static int comparisonCount = 0;

    // Find first occurrence
    private static int findFirst(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            comparisonCount++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                result = mid;
                high = mid - 1; // search left
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // Find last occurrence
    private static int findLast(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;

        while (low <= high) {
            comparisonCount++;
            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                result = mid;
                low = mid + 1; // search right
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        String[] logs = {"accB", "accA", "accB", "accC"};

        // Linear Search (unsorted)
        linearSearch(logs, "accB");

        // Sort before Binary Search
        Arrays.sort(logs);

        System.out.println("\nSorted Logs: " + Arrays.toString(logs));

        // Reset comparison counter
        comparisonCount = 0;

        // Binary Search
        binarySearch(logs, "accB");
    }
}