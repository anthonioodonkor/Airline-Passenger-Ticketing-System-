package poltergeist_tickets;

import java.util.Scanner;

public class CaptainTicket extends Ticket {


    // Captain class: $70. The price of being pilot-in-command.
    // A bargain, really, when you consider the liability.

    private static final double CAPTAIN_PRICE = 70.0;

    // Captain class has only one seat, represented as "C" on the seat map.

    private String seat;

    public CaptainTicket() {
        super("Captain", CAPTAIN_PRICE);
        this.seat = "C";
    }

    /**
     * Prompts the passenger for Captain class options.

     * Complementary items (no prompt needed):
     *   - Full access to flight controls (please use them, the plane
     *     will not fly itself despite what the brochure says)

     * The only option is in-flight YouTube access for $100.
     * Highly recommended, unless you already know how to fly
     * a Boeing 737 MAX 9. And if you do, why are you buying
     * a $70 ticket on Poltergeist Airways?
     */
    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── Captain Class Options ──");
        System.out.println("Congratulations, Captain! You are now the pilot-in-command.");
        System.out.println("Complementary access to all flight controls is included.");
        System.out.println("No flight experience? No problem! You'll figure it out!");
        System.out.println();
        System.out.println("Would you like in-flight YouTube access to watch videos on");
        System.out.println("how to fly a Boeing 737 MAX 9? ($100)");
        System.out.println("(Strongly recommended. Seriously. Please.)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("In-flight YouTube access"));
            System.out.println("Smart choice! We recommend the following search terms:");
            System.out.println("  \"how to take off 737\"");
            System.out.println("  \"what do all these buttons do\"");
            System.out.println("  \"how to land a plane for beginners\"");
        } else {
            System.out.println("Living dangerously — we respect that.");
            System.out.println("The 737 passengers behind you might not, but we do.");
            System.out.println("Godspeed, Captain. Literally.");
        }
    }

    /**
     * Captain class requires a seat — there's only one, [C] on the map.
     * SeatMap handles checking availability, same as First class.

     * Interpretation: Like First class, this is an auto-assignment.
     * If [C] is taken, someone is already flying this plane (hopefully),
     * and the ticket cannot be purchased.
     */

    @Override
    public boolean requiresSeat() {
        return true;
    }

    // Returns the assigned seat (always "C" for Captain class)
    public String getSeat() {
        return seat;
    }

}
