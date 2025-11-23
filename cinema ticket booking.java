import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CinemaTicketSystem {

    static String[] rowNames = {"A","B","C","D","E","F","G","H","I","J"};
    static int seatsPerRow = 12;

    // Price mapping
    static HashMap<String, Integer> priceMap = new HashMap<>();

    public static void main(String[] args) {

        priceMap.put("A", 250);
        priceMap.put("B", 250);
        priceMap.put("C", 250);
        priceMap.put("D", 250);
        priceMap.put("E", 250);

        priceMap.put("F", 120);
        priceMap.put("G", 120);
        priceMap.put("H", 120);

        priceMap.put("I", 60);
        priceMap.put("J", 60);

        Scanner sc = new Scanner(System.in);

        // Create seating layout (O = empty, X = booked)
        ArrayList<ArrayList<String>> seats = new ArrayList<>();

        for (int i = 0; i < rowNames.length; i++) {
            ArrayList<String> row = new ArrayList<>();
            for (int j = 0; j < seatsPerRow; j++) {
                row.add("O");
            }
            seats.add(row);
        }

        while (true) {
            System.out.println("\n=== CINEMA TICKET BOOKING SYSTEM ===");
            displaySeats(seats);

            System.out.println("1. Book Seat");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Row (A-J): ");
                String rowLetter = sc.next().toUpperCase();

                System.out.print("Enter Seat Number (1-12): ");
                int seatNo = sc.nextInt();

                bookSeat(seats, rowLetter, seatNo);

            } else if (choice == 2) {
                System.out.println("Thank you for using the system!");
                break;

            } else {
                System.out.println("Invalid option!");
            }
        }
    }

    // Display seating layout
    public static void displaySeats(ArrayList<ArrayList<String>> seats) {
        System.out.println("\nSeat Layout (O = Available, X = Booked)\n");

        for (int i = 0; i < rowNames.length; i++) {
            System.out.print(rowNames[i] + "  ");
            for (int j = 0; j < seatsPerRow; j++) {
                System.out.print(seats.get(i).get(j) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // Booking logic
    public static void bookSeat(ArrayList<ArrayList<String>> seats, String rowLetter, int seatNo) {

        if (!priceMap.containsKey(rowLetter) || seatNo < 1 || seatNo > seatsPerRow) {
            System.out.println("Invalid row or seat number!");
            return;
        }

        int rowIndex = rowLetter.charAt(0) - 'A';

        if (seats.get(rowIndex).get(seatNo - 1).equals("X")) {
            System.out.println("Seat already booked!");
            return;
        }

        int price = priceMap.get(rowLetter);
        System.out.println("Ticket price for Row " + rowLetter + ": ₹" + price);

        Scanner sc = new Scanner(System.in);
        System.out.print("Confirm booking (yes/no): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            seats.get(rowIndex).set(seatNo - 1, "X");
            System.out.println("Seat booked successfully!");
        } else {
            System.out.println("Booking cancelled.");
        }
    }
}
