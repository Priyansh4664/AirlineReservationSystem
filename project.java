import java.util.Scanner;

public class project {
    // Array to store seat status (false = available, true = reserved)
    private static boolean[] seats = new boolean[10];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            // Display Menu
            System.out.println("1. Reserve a seat");
            System.out.println("2. View all seats");
            System.out.println("3. Exit");
            int choice = input.nextInt();

            if (choice == 1) {
                reserveSeat(input);
            } else if (choice == 2) {
                viewSeats();
            } else if (choice == 3) {
                break; // Exit the loop and program
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        input.close();
    }

    private static void reserveSeat(Scanner input) {
        System.out.print("Enter seat number (1-10): ");
        int seatNum = input.nextInt();

        // Check if the seat number is within bounds and available
        if (seatNum >= 1 && seatNum <= 10 && !seats[seatNum - 1]) {
            seats[seatNum - 1] = true;
            System.out.println("Seat reserved successfully.");
        } else {
            System.out.println("Sorry, this seat is either invalid or already reserved.");
        }
    }

    private static void viewSeats() {
        for (int i = 0; i < seats.length; i++) {
            String status = seats[i] ? "Reserved" : "Available";
            System.out.println("Seat " + (i + 1) + ": " + status);
        }
    }
}