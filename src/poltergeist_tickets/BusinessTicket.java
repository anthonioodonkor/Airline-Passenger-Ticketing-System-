package poltergeist_tickets;

import java.util.Scanner;

/**
 * Business class — this class means business!

 * Business class passengers are treated to complementary seats — specifically,
 * the super comfy MIDDLE seats. Research has shown that passengers enjoy the
 * middle seat the most because:
 *   - Unlike the aisle seat, you won't be bumped by the food cart.
 *   - Unlike the window seat, you won't be sucked out of a Boeing 737 MAX 9
 *     when the door plug blows off mid-flight.

 * Poltergeist Airways is proud to have a fleet of all Boeing 737 MAX 9 aircraft.
 * Your safety is held in place by good vibes.

 * One complementary carry-on bag is included. A second carry-on bag is available
 * for an additional fee, because at Poltergeist, we do not believe in additional
 * fees! (We just charge them anyway.)

 * Valid seats: B1-B7 and E1-E7 (middle seats only, 14 total).
 */

public class BusinessTicket extends Ticket {


    // Business class: $20. Includes a seat! An actual seat!
    // That's $15 more than Steerage, but you're no longer standing on a bag.

    private static final double BUSINESS_PRICE = 20.0;

    // The seat assigned to this passenger (e.g., "B3", "E5")

    private String seat;

    public BusinessTicket() {
        super("Business", BUSINESS_PRICE);
        this.seat = null;
    }

    /**
     * Prompts the passenger for Business-specific options.
     *
     * One carry-on bag is complementary (how generous!).
     * The only option is a second carry-on bag for $100.
     *
     * Interpretation: The spec says "1 complementary carry-on bag allowed"
     * and "A second carry-on bag is allowed, for an additional fee."
     * So the first bag is free, the second bag is the option.
     */

    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── Business Class Options ──");
        System.out.println("One complementary carry-on bag is included with your ticket.");
        System.out.println("Would you like a second carry-on bag? ($100)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("Second carry-on bag"));
            System.out.println("Two bags secured! Twice the overhead bin space in your super comfy middle seat.");
        } else {
            System.out.println("One bag it is. More legroom for your middle seat experience!");
        }
    }

    /**
     * Business class has seats — the glorious middle seats.
     * Returns true so the menu knows to trigger seat selection via SeatMap.
     */
    @Override
    public boolean requiresSeat() {
        return true;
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
