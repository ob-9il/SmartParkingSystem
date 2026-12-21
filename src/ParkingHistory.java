import java.util.LinkedList;

public class ParkingHistory {

    private LinkedList<String> history = new LinkedList<>();

    // Add operation to history
    public void addHistory(String operation) {
        history.add(operation);
    }

    // Display history
    public void displayHistory() {

        if (history.isEmpty()) {
            System.out.println("No history available!");
            return;
        }

        System.out.println("\n===== PARKING HISTORY =====");

        for (String record : history) {
            System.out.println(record);
        }
    }
}