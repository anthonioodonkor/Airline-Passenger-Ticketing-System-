package poltergeist_tickets;

import java.util.Scanner;

/**
 * Premium class — this class also kind of means business!

 * Premium passengers get the aisle or window seats (rows A, C, D, F).
 * Research has shown that these seats are preferred over the middle seat
 * when a passenger class exists such that the passengers of that class
 * spend more money on their seat.

 * A middle seat can be selected instead for an additional fee, because
 * apparently some passengers enjoy paying extra for a downgrade.

 * Valid seats: A1-A7, C1-C7, D1-D7, F1-F7 (aisle/window, 28 total).
 * Middle seats B1-B7, E1-E7 also available as a paid option.
 */

public class PremiumTicket extends Ticket {

    // Premium class: $30. For those who kind of mean business.
    private static final double PREMIUM_PRICE = 30.0;

    // The seat assigned to this passenger (e.g., "A3", "D5")
    private String seat;

    // Whether the passenger opted to select a middle seat instead.
    // SeatMap needs to know this to allow B/E row selection.
    private boolean middleSeatOption;

    public PremiumTicket() {
        super("Premium", PREMIUM_PRICE);
        this.seat = null;
        this.middleSeatOption = false;
    }

    /**
     * Prompts the passenger for Premium-specific options.
     *
     * The only option is selecting a middle seat instead of aisle/window.
     * Why anyone would pay $100 extra to sit between two strangers when
     * they could have an aisle or window seat is beyond us, but
     * Poltergeist Airways is not here to question your life choices.
     *
     * Interpretation: The spec says "A middle seat can be selected instead,
     * for an additional fee." This means middle seats (B/E rows) are only
     * available to Premium passengers if they pay for this option.
     * Otherwise, they're restricted to A, C, D, F rows.
     */
    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── Premium Class Options ──");
        System.out.println("You may select from any aisle or window seat (rows A, C, D, F).");
        System.out.println("Would you like the option to select a middle seat instead? ($100)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("Middle seat selection"));
            middleSeatOption = true;
            System.out.println("Middle seat unlocked! You now have access to the seats that");
            System.out.println("Business class passengers get for free. Money well spent!");
        } else {
            System.out.println("Sticking with aisle or window — the seats with a view");
            System.out.println("(of the emergency exit or the food cart, respectively).");
        }
    }

    /**
     * Returns whether the passenger paid for the middle seat option.
     * SeatMap uses this to determine if B/E rows are valid selections.
     */
    public boolean hasMiddleSeatOption() {
        return middleSeatOption;
    }

    // Sets the assigned seat (called by SeatMap after selection)
    public void setSeat(String seat) {
        this.seat = seat;
    }

    // Returns the assigned seat
    public String getSeat() {
        return seat;
    }

}
