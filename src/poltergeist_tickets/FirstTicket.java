package poltergeist_tickets;

import java.util.Scanner;

public class FirstTicket extends Ticket {


    // First class: $50. Includes a front-row seat to whatever happens next.

    private static final double FIRST_PRICE = 50.0;

    // First class has only one seat, represented as "F" on the seat map.
    // No need to store it — SeatMap tracks whether it's taken.

    private String seat;

    public FirstTicket() {
        super("First", FIRST_PRICE);
        this.seat = "F";
    }

    /**
     * Prompts the passenger for First class options.

     * Complementary items (no prompt needed):
     *   - Flight instruments (airspeed, altitude, etc.)
     *   - Beer and wine, shared with the captain

     * The only option is the yoke and rudder pedals for $100.
     * Because why just watch the flight instruments when you
     * could actively interfere with the flight path?
     */

    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── First Class Options ──");
        System.out.println("Complementary flight instruments are included — monitor your");
        System.out.println("airspeed and altitude in real time! Knowledge is power.");
        System.out.println("Complementary beer and wine are also included, shared with the captain.");
        System.out.println();
        System.out.println("Would you like yoke and rudder pedals to help fly the plane? ($100)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("Yoke and rudder pedals"));
            System.out.println("Excellent! You and the captain can now fight over the controls.");
            System.out.println("We recommend arm-wrestling for control authority at cruising altitude.");
        } else {
            System.out.println("Probably wise. Sit back, enjoy your drink, and watch the instruments.");
            System.out.println("If the altitude starts dropping rapidly, that's just turbulence. Probably.");
        }
    }

    /**
     * First class does require a seat, but there's only one — [F] on the map.
     * SeatMap handles checking whether it's already taken.

     * Interpretation: Since there's only one seat and no choice to make,
     * seat "selection" is really just seat "assignment." SeatMap will
     * auto-assign [F] if available, rather than prompting for input.
     */

    @Override
    public boolean requiresSeat() {
        return true;
    }

    // Returns the assigned seat (always "F" for First class)
    public String getSeat() {
        return seat;
    }

}
