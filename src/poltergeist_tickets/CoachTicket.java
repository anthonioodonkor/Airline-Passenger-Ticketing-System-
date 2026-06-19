package poltergeist_tickets;

import java.util.Scanner;

public class CoachTicket extends Ticket {

    // Coach class: $10. Double the price of Steerage, double the luxury.
    // You get a handrail. What more could you want?

    private static final double COACH_PRICE = 10.0;

    public CoachTicket() {
        super("Coach", COACH_PRICE);
    }

    /**
     * Prompts the passenger for Coach-specific options.

     * The only option is a carry-on bag — yes, the bag itself is the option.
     * At Poltergeist, we do not believe in additional fees!
     * ...unless you want to bring your belongings with you.
     */
    @Override
    public void configureOptions(Scanner scanner) {
        System.out.println("\n── Coach Class Options ──");
        System.out.println("A complementary handrail is included with your ticket. You're welcome.");
        System.out.println("Would you like to bring a carry-on bag? ($100)");
        System.out.print("Enter (Y/N): ");

        String input = scanner.nextLine().trim().toUpperCase();
        while (!input.equals("Y") && !input.equals("N")) {
            System.out.print("Please enter Y or N: ");
            input = scanner.nextLine().trim().toUpperCase();
        }

        if (input.equals("Y")) {
            addOption(new TicketOption("Carry-on bag"));
            System.out.println("Bag approved! Good luck holding it and the handrail at the same time.");
        } else {
            System.out.println("Traveling light — bold strategy. Both hands free for the handrail!");
        }
    }

    /**
     * Coach class does not have seats. Passengers stand with the handrail
     * for support, which is honestly more than Steerage gets.

     * Capacity (200) is tracked in SeatMap alongside Steerage.
     */

    @Override
    public boolean requiresSeat() {
        return false;
    }


}
