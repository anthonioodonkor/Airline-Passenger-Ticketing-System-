package poltergeist_tickets;

import java.util.Scanner;

/**
 * Steerage class — the cheapest ticket Poltergeist Airways has to offer.

 * At most airlines, steerage passengers are thrown into the cargo hold like cattle.
 * At Poltergeist, we treat our passengers with the utmost respect by letting them
 * stand in a designated seat-less area toward the rear of the aircraft.

 * One carry-on bag is allowed, but since there are no overhead bins, the passenger
 * must stand on top of it. Holding it instead is available... for an additional fee.

 * Deep-vein thrombosis? Not on our watch.
 */

public class SteerageTicket extends Ticket {

    // Steerage class: $5. A small price to pay for the privilege of standing.
    private static final double STEERAGE_PRICE = 5.0;

    public SteerageTicket() {
        super("Steerage", STEERAGE_PRICE);
    }

    /**
     * Prompts the passenger for Steerage-specific options.

     * The only option available is choosing to hold the carry-on bag
     * instead of standing on it. Because apparently standing on luggage
     * is the default experience at Poltergeist Airways.
     */
    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── Steerage Class Options ──");
        System.out.println("Your carry-on bag will serve as your floor mat for the flight.");
        System.out.println("Would you prefer to hold your carry-on bag instead? ($100)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("Hold carry-on bag"));
            System.out.println("Great choice! Your arms will thank you. Your back will not.");
        } else {
            System.out.println("Enjoy standing on your bag! Please wear flat shoes.");
        }
    }

    /**
     * Steerage class does not have seats — passengers stand in a designated
     * seat-less area. No seat selection is needed.

     * Interpretation: Steerage capacity (493) is tracked in SeatMap,
     * not in this class, since SeatMap owns all seating/standing state.
     */
    @Override
    public boolean requiresSeat() {
        return false;
    }

}
