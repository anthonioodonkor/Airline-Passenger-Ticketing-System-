package poltergeist_tickets;

/**
 * Represents an optional add-on that a passenger can select "for an additional fee."
 * Each option has a flat fee of $100 as specified in the requirements.
 */

public class TicketOption {


    // The name/description of this option (e.g., "Hold carry-on bag")
    private String name;

    // Every option costs a flat $100
    private double fee;

    /**
     * Creates a new TicketOption with the given name.
     * Fee is always $100 per the spec.
     */
    public TicketOption(String name) {
        this.name = name;
        this.fee = 100.0;
    }

    // Returns the name of this option
    public String getName() {
        return name;
    }

    // Returns the fee for this option ($100)
    public double getFee() {
        return fee;
    }

    @Override
    public String toString() {
        return name + " ($" + String.format("%.2f", fee) + ")";
    }


}
