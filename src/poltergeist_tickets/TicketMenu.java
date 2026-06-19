package poltergeist_tickets;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TicketMenu {

    // All purchased tickets. Poltergeist doesn't care about your name,
    // only the extraction of money from your wallet.
    private List<Ticket> tickets;

    // The one and only seat map for the one and only Poltergeist aircraft.
    // Research has shown that most passengers dislike choice,
    // so we only offer one flight. Where are you going? It's a surprise!
    private SeatMap seatMap;

    // Single scanner for all user input throughout the application
    private Scanner scanner;

    public TicketMenu() {
        tickets = new ArrayList<>();
        seatMap = new SeatMap();
        scanner = new Scanner(System.in);
    }

    // ═══════════════════════════════════════════════════════════════
    //  MAIN MENU LOOP
    // ═══════════════════════════════════════════════════════════════

    /**
     * Runs the main application loop. Presents three options:
     *   1. Add a new ticket
     *   2. Display current seat map
     *   3. Exit
     *
     * Loops until the passenger selects exit or the plane reaches
     * its maximum capacity of 737 passengers (MAXimum capacity, get it?).
     */
    public void run() {
        System.out.println("══════════════════════════════════════════════");
        System.out.println("    Welcome to Poltergeist Airways!");
        System.out.println("    \"There are budget airlines, then");
        System.out.println("     there is Poltergeist Airways!\"");
        System.out.println("══════════════════════════════════════════════");
        System.out.println("  Fleet: Boeing 737 MAX 9 (all of them)");
        System.out.println("  Destination: Surprise!");
        System.out.println("  Pilots: None (you'll figure it out)");
        System.out.println("══════════════════════════════════════════════");

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTicket();
                    break;
                case "2":
                    seatMap.displaySeatMap();
                    break;
                case "3":
                    running = false;
                    System.out.println("\nThank you for choosing Poltergeist Airways!");
                    System.out.println("We hope your flight is... an experience.");
                    System.out.println("Please remember: the door plugs are held on by good vibes.");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                    break;
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu options.
     * Simple, clean, and about as reliable as a 737 MAX door plug.
     */
    private void displayMenu() {
        System.out.println("\n──── Main Menu ────");
        System.out.println("1. Add a new ticket");
        System.out.println("2. Display current seat map");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
    }

    // ═══════════════════════════════════════════════════════════════
    //  TICKET PURCHASING FLOW
    // ═══════════════════════════════════════════════════════════════

    /**
     * Handles the full ticket purchasing flow:
     *   1. Passenger selects a class
     *   2. Ticket configures its own options (polymorphism in action)
     *   3. SeatMap assigns a seat (or standing spot)
     *   4. Price summary is displayed
     *   5. Ticket is added to the purchased list
     *
     * If seat assignment fails (class full), the ticket is NOT purchased.
     * No refunds, but then again, no charge either. How generous of us.
     */
    private void addTicket() {
        // Step 1: Select passenger class
        Ticket ticket = selectPassengerClass();
        if (ticket == null) {
            // Passenger cancelled or entered invalid input
            return;
        }

        // Step 2: Configure class-specific options (polymorphism!)
        // Each ticket subclass handles its own option prompts.
        // TicketMenu doesn't need to know what the options are —
        // it just calls configureOptions() and lets the child class handle it.
        ticket.configureOptions(scanner);

        // Step 3: Assign seat or standing spot via SeatMap
        boolean assigned = seatMap.assignSeat(ticket, scanner);

        if (!assigned) {
            // Class is full — cannot complete purchase
            System.out.println("\nTicket purchase cancelled — selected class is at full capacity.");
            System.out.println("Consider upgrading to Captain class. We hear it's... available.");
            return;
        }

        // Step 4: Display price breakdown
        ticket.displayPriceSummary();

        // Step 5: Store the purchased ticket
        tickets.add(ticket);
        System.out.println("Ticket purchased successfully! Total tickets sold: " + tickets.size());
    }

    /**
     * Prompts the passenger to select a passenger class.
     * Returns a new Ticket subclass instance, or null if cancelled.
     *
     * Interpretation: The spec says to prompt for passenger class.
     * We display all six classes with prices and let the passenger choose.
     * An option to go back to the main menu is included (option 7),
     * because even at Poltergeist, we believe in second thoughts.
     */
    private Ticket selectPassengerClass() {
        System.out.println("\n──── Select Passenger Class ────");
        System.out.println("1. Steerage    - $5.00   (standing, rear of aircraft)");
        System.out.println("2. Coach       - $10.00  (standing, with handrail)");
        System.out.println("3. Business    - $20.00  (middle seats, super comfy)");
        System.out.println("4. Premium     - $30.00  (aisle/window seats)");
        System.out.println("5. First       - $50.00  (next to the captain, cockpit view)");
        System.out.println("6. Captain     - $70.00  (you're flying the plane!)");
        System.out.println("7. Cancel      - return to main menu");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return new SteerageTicket();
            case "2":
                return new CoachTicket();
            case "3":
                return new BusinessTicket();
            case "4":
                return new PremiumTicket();
            case "5":
                return new FirstTicket();
            case "6":
                return new CaptainTicket();
            case "7":
                System.out.println("Returning to main menu.");
                return null;
            default:
                System.out.println("Invalid choice. Returning to main menu.");
                return null;
        }
    }


}
