package poltergeist_tickets;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Abstract base class for all Poltergeist Airways tickets.

 * A "ticket" is an abstract concept — much like passenger safety at Poltergeist Airways.
 * You can't just buy a generic "ticket," you must commit to a specific class of suffering.

 * Each child class overrides configureOptions() to prompt for its own class-specific
 * options (polymorphism), keeping the pricing logic centralized here.
 */

public abstract class Ticket {

    // Base price for the selected passenger class ($5 to $70 — the actual ticket
    // cost before Poltergeist reminds you that breathing costs extra)
    private double basePrice;

    // Display name of the passenger class (e.g., "Steerage", "Captain")
    private String className;

    // List of optional add-ons selected by the passenger, each costing $100.
    // Because at Poltergeist, "we do not believe in additional fees!" ...except when we do.
    private List<TicketOption> options;

    // ──── Mandatory fees ────
    // These are applied to ALL ticket classes. There is no escaping them.

    // Herding passengers onto a plane is a lot of work!

    private final double BOARDING_FEE = 500.0;

    // Oxygen Fee: "Like to breathe air while flying? So do we!"

    private final double OXYGEN_FEE = 1000.0;

    // Added Value Fee: "We see this in Europe, and while we are not sure what it is,
    // we figure that there is a lot of value in flying with us!"

    private final double VALUE_ADDED_TAX = 1500.0;

    /**
     * Constructs a Ticket with the given class name and base price.
     * Options list starts empty — child classes populate it via configureOptions().
     */
    public Ticket(String className, double basePrice) {
        this.className = className;
        this.basePrice = basePrice;
        this.options = new ArrayList<>();
    }

    /**
     * Abstract method — each child class implements this to prompt the passenger
     * for its specific set of options. This is where polymorphism earns its paycheck,
     * unlike Poltergeist's nonexistent pilots.
     */
    public abstract void configureOptions(Scanner scanner);

    /**
     * Whether this ticket class requires a seat selection.
     * Steerage and Coach passengers stand (by design, not by accident),
     * so they return false. All other classes return true.

     * Child classes can override this if they don't need seat selection.
     */
    public boolean requiresSeat() {
        return true;
    }

    /**
     * Adds an option to this ticket's list.
     * Called by child classes during configureOptions().
     */
    protected void addOption(TicketOption option) {
        options.add(option);
    }

    /**
     * Calculates the total ticket price:
     * base class price + $100 per option + mandatory fees

     * The formula is simple. The emotional damage of seeing the total is not.
     */
    public double calculateTotal() {
        double optionsTotal = 0.0;
        for (TicketOption option : options) {
            optionsTotal += option.getFee();
        }
        return basePrice + optionsTotal + BOARDING_FEE + OXYGEN_FEE + VALUE_ADDED_TAX;
    }

    /**
     * Displays a full breakdown of the ticket price, including:
     * - Passenger class and base price
     * - Each selected option
     * - Mandatory fees (the real cost of flying Poltergeist)
     * - Final total
     */
    public void displayPriceSummary() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("       POLTERGEIST AIRWAYS RECEIPT     ");
        System.out.println("  \"There are budget airlines, then    ");
        System.out.println("       there is Poltergeist Airways!\"  ");
        System.out.println("══════════════════════════════════════");

        System.out.printf("  Passenger Class: %-18s $%.2f%n", className, basePrice);

        // Display each selected option

        if (!options.isEmpty()) {
            System.out.println("  ── Selected Options ──");
            for (TicketOption option : options) {
                System.out.printf("    %-30s $%.2f%n", option.getName(), option.getFee());
            }
        }

        // Mandatory fees — the part where the passenger realizes
        // that $5 Steerage ticket was too good to be true

        System.out.println("  ── Mandatory Fees ──");
        System.out.printf("    %-30s $%.2f%n", "Boarding plane fee", BOARDING_FEE);
        System.out.printf("    %-30s $%.2f%n", "Oxygen fee", OXYGEN_FEE);
        System.out.printf("    %-30s $%.2f%n", "Value added tax", VALUE_ADDED_TAX);

        System.out.println("══════════════════════════════════════");
        System.out.printf("  TOTAL: $%.2f%n", calculateTotal());
        System.out.println("══════════════════════════════════════\n");
    }

    // ──── Getters ────

    public String getClassName() {
        return className;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public List<TicketOption> getOptions() {
        return options;
    }


}
