import java.util.*;

public class Week_3_and_4 {

    // ================= LINEAR SEARCH =================
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear: Not found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // ================= BINARY SEARCH (INSERTION POINT) =================
    public static int findInsertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                System.out.println("Binary: Found at index " + mid);
                System.out.println("Comparisons: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary: Not found, insertion index = " + low);
        System.out.println("Comparisons: " + comparisons);
        return low;
    }

    // ================= FLOOR =================
    public static Integer findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer floor = null;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    // ================= CEILING =================
    public static Integer findCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer ceiling = null;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                ceiling = arr[mid];
                high = mid - 1;
            }
        }
        return ceiling;
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        int[] unsorted = {50, 10, 100, 25};
        int target = 30;

        // Linear Search (unsorted)
        linearSearch(unsorted, target);

        // Sort for binary search
        Arrays.sort(unsorted);
        System.out.println("\nSorted Risks: " + Arrays.toString(unsorted));

        // Binary Search + insertion point
        int index = findInsertionPoint(unsorted, target);

        // Floor & Ceiling
        Integer floor = findFloor(unsorted, target);
        Integer ceiling = findCeiling(unsorted, target);

        System.out.println("\nFloor(" + target + "): " + floor);
        System.out.println("Ceiling(" + target + "): " + ceiling);
    }
}