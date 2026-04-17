import java.util.*;

// Client Model
class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return name + ":" + riskScore;
    }
}

// Main Class
public class Week_3_and_4 {

    // Bubble Sort (Ascending by riskScore)
    public static void bubbleSort(Client[] clients) {
        int n = clients.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j + 1].riskScore) {

                    // swap
                    Client temp = clients[j];
                    clients[j] = clients[j + 1];
                    clients[j + 1] = temp;

                    swaps++;
                    swapped = true;

                    // visualize swap
                    System.out.println("Swap: " + Arrays.toString(clients));
                }
            }

            if (!swapped) break; // optimization
        }

        System.out.println("\nBubble Sort (Ascending): " + Arrays.toString(clients));
        System.out.println("Total Swaps: " + swaps);
    }

    // Insertion Sort (Descending by riskScore, then accountBalance)
    public static void insertionSort(Client[] clients) {
        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;

            // Descending order + secondary sort
            while (j >= 0 && compare(clients[j], key) < 0) {
                clients[j + 1] = clients[j];
                j--;
            }

            clients[j + 1] = key;
        }

        System.out.println("\nInsertion Sort (Descending): " + Arrays.toString(clients));
    }

    // Comparator logic
    private static int compare(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c1.riskScore, c2.riskScore);
        }
        return Double.compare(c1.accountBalance, c2.accountBalance);
    }

    // Top N highest risk clients
    public static void topRisks(Client[] clients, int topN) {
        System.out.print("\nTop " + topN + " High Risk Clients: ");

        for (int i = 0; i < Math.min(topN, clients.length); i++) {
            System.out.print(clients[i].name + "(" + clients[i].riskScore + ") ");
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        // Bubble Sort (ascending)
        Client[] bubbleArray = clients.clone();
        bubbleSort(bubbleArray);

        // Insertion Sort (descending)
        Client[] insertionArray = clients.clone();
        insertionSort(insertionArray);

        // Top 3 risks
        topRisks(insertionArray, 3);
    }
}