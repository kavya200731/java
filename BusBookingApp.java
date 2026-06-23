import java.util.Scanner;

class BusBookingAppDuplicate {

    // 9 rows, 6 seats per row => 54 seats
    private static final int ROWS = 9;
    private static final int COLS = 6;

    // stores seat status
    // "Available" or "Booked"
    private static final String[][] seats = new String[ROWS][COLS];

    public static void main(String[] args) {
        initSeats();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== BUS SEAT BOOKING ===");
            displaySeats();

            System.out.print("\nDo you want to book a seat? (yes/no): ");
            String ans = sc.nextLine().trim().toLowerCase();

            if (ans.equals("no")) {
                System.out.println("Thanks for your visit.");
                break;
            } else if (!ans.equals("yes")) {
                System.out.println("Invalid choice. Type 'yes' or 'no'.");
                continue;
            }

            int row = readIntInRange(sc, "Select your row (1-9): ", 1, ROWS) - 1;
            int col = readIntInRange(sc, "Select your seat (1-6): ", 1, COLS) - 1;

            bookSeat(row, col);
        }
    }

    private static void initSeats() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                seats[i][j] = "Available";
            }
        }
    }

    private static void displaySeats() {
        System.out.println("\nSeat Layout (Row x Seat):");
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                // show booked vs available
                String val = seats[i][j].equals("Available") ? "A" : "B";
                System.out.print(val + "  ");
            }
            System.out.println();
        }
        System.out.println("\nLegend: A = Available, B = Booked");
    }

    private static void bookSeat(int row, int col) {
        if (seats[row][col].equals("Available")) {
            seats[row][col] = "Booked";
            System.out.printf("Your ticket is booked! (Row %d, Seat %d)\n", row + 1, col + 1);
        } else {
            System.out.printf("Seat is not available. (Row %d, Seat %d)\n", row + 1, col + 1);
        }
    }

    private static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v >= min && v <= max) return v;
                System.out.printf("Please enter a number between %d and %d.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}

