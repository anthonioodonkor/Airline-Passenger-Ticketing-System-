package poltergeist_tickets;

import java.util.Scanner;

public class SeatMap {

    // 6 rows (A=0, B=1, C=2, D=3, E=4, F=5) x 7 columns (1-7 mapped to 0-6)
    // true = seat has been purchased

    private boolean[][] seats;

    // Single-seat classes

    private boolean firstTaken;
    private boolean captainTaken;

    // Standing-only class counters

    private int steerageCount;
    private int coachCount;

    // Capacity limits — because even Poltergeist has limits (just not moral ones)

    private final int MAX_STEERAGE = 493;
    private final int MAX_COACH = 200;

    /**
     * Initializes an empty seat map. All seats available,
     * no standing passengers, and nobody flying the plane.
     */
    public SeatMap() {
        seats = new boolean[6][7];
        firstTaken = false;
        captainTaken = false;
        steerageCount = 0;
        coachCount = 0;
    }

    // ═══════════════════════════════════════════════════════════════
    //  SEAT MAP DISPLAY
    // ═══════════════════════════════════════════════════════════════

    /**
     * Displays the full ASCII seat map including:
     *   - The airplane outline with nose, cockpit seats [F] and [C]
     *   - The Business/Premium cabin (rows A-F, columns 1-7)
     *   - Door plug markers (**) above seats A5 and F5
     *   - Purchased seats shown as [XX], cockpit seats as [X]
     *   - Steerage and Coach passenger counts
     *
     * Passengers expect the best ASCII art available, and at Poltergeist,
     * we deliver only the finest monospaced graphics.
     */
    public void displaySeatMap() {
        System.out.println();

        // Cockpit seat labels — [X] if taken, [F]/[C] if available
        String firstSeat = firstTaken ? "[X]" : "[F]";
        String captainSeat = captainTaken ? "[X]" : "[C]";

        // Build the seat map — the airplane is viewed from above,
        // nose on the left, cabin on the right
        String border = "     ----------------------**------------";

        System.out.println(border);
        System.out.println("  /  | " + buildRowString(5));  // Row F (top of cabin)
        System.out.println(" /   | " + buildRowString(4));  // Row E
        System.out.println(firstSeat + "  | " + buildRowString(3));  // Row D, with First class seat
        System.out.println(captainSeat + "  | " + buildRowString(2));  // Row C, with Captain seat
        System.out.println(" \\   | " + buildRowString(1));  // Row B
        System.out.println("  \\  | " + buildRowString(0));  // Row A (bottom of cabin)
        System.out.println(border);

        // Standing class passenger counts
        System.out.println();
        System.out.println("  Steerage passengers: " + steerageCount + " / " + MAX_STEERAGE
                + " (standing, rear of aircraft)");
        System.out.println("  Coach passengers:    " + coachCount + " / " + MAX_COACH
                + " (standing, with complementary handrail)");
        System.out.println();
    }

    /**
     * Builds the seat string for a given row.
     * Available seats show as [F1], [B3], etc.
     * Purchased seats show as [XX].
     */
    private String buildRowString(int rowIndex) {
        char rowLabel = (char) ('A' + rowIndex);
        StringBuilder sb = new StringBuilder();
        for (int col = 0; col < 7; col++) {
            if (seats[rowIndex][col]) {
                sb.append("[XX]");
            } else {
                sb.append("[").append(rowLabel).append(col + 1).append("]");
            }
            // Add space between seats, but not after the last one
            if (col < 6) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    // ═══════════════════════════════════════════════════════════════
    //  SEAT ASSIGNMENT
    // ═══════════════════════════════════════════════════════════════

    /**
     * Main entry point for assigning a seat (or standing spot) to a ticket.
     * Routes to the appropriate handler based on ticket type.

     * Returns true if assignment was successful, false if the class is full.
     * A return of false means the ticket should NOT be added to the purchased list.
     */
    public boolean assignSeat(Ticket ticket, Scanner scanner) {

        // ── Standing classes ──
        if (ticket instanceof SteerageTicket) {
            return assignSteerage();
        }

        if (ticket instanceof CoachTicket) {
            return assignCoach();
        }

        // ── Single-seat classes ──
        if (ticket instanceof FirstTicket) {
            return assignFirst();
        }

        if (ticket instanceof CaptainTicket) {
            return assignCaptain();
        }

        // ── Cabin seat selection ──
        // Display the map so the passenger can see available seats
        displaySeatMap();

        if (ticket instanceof BusinessTicket) {
            return selectBusinessSeat((BusinessTicket) ticket, scanner);
        }

        if (ticket instanceof PremiumTicket) {
            return selectPremiumSeat((PremiumTicket) ticket, scanner);
        }

        // Should never reach here unless Poltergeist adds a new class
        // (they probably will — "Cargo Hold Class" is rumored)
        return false;
    }

    // ── Standing class handlers ──

    /**
     * Assigns a standing spot in Steerage class.
     * No seats, no overhead bins, just you and your bag-podium.
     */
    private boolean assignSteerage() {
        if (steerageCount >= MAX_STEERAGE) {
            System.out.println("Steerage class is at full capacity (" + MAX_STEERAGE + " passengers).");
            System.out.println("Even the bag-standing area has its limits.");
            return false;
        }
        steerageCount++;
        System.out.println("Steerage spot confirmed! You are standing passenger #" + steerageCount + ".");
        return true;
    }

    /**
     * Assigns a standing spot in Coach class.
     * Like Steerage, but with the luxury of a handrail.
     */
    private boolean assignCoach() {
        if (coachCount >= MAX_COACH) {
            System.out.println("Coach class is at full capacity (" + MAX_COACH + " passengers).");
            System.out.println("There's only so much handrail to go around.");
            return false;
        }
        coachCount++;
        System.out.println("Coach spot confirmed! You are standing passenger #" + coachCount + ".");
        System.out.println("Your complementary handrail awaits.");
        return true;
    }

    // ── Single-seat class handlers ──

    /**
     * Assigns the First class seat [F].

     * Interpretation: Since there's only one seat and no choice involved,
     * this is an auto-assignment. The passenger doesn't "select" the seat —
     * they get it or they don't.
     */
    private boolean assignFirst() {
        if (firstTaken) {
            System.out.println("The First class seat [F] is already occupied.");
            System.out.println("Someone is already enjoying complementary beer with the captain.");
            return false;
        }
        firstTaken = true;
        System.out.println("First class seat [F] assigned! Enjoy the cockpit view.");
        System.out.println("Your flight instruments and complimentary drinks await.");
        return true;
    }

    /**
     * Assigns the Captain class seat [C].

     * Interpretation: Same as First class — auto-assignment of the single seat.
     * If this seat is already taken, someone is already flying the plane. Hopefully.
     */
    private boolean assignCaptain() {
        if (captainTaken) {
            System.out.println("The Captain class seat [C] is already occupied.");
            System.out.println("Someone is already flying this plane. Hopefully.");
            return false;
        }
        captainTaken = true;
        System.out.println("Captain seat [C] assigned! You are now the pilot-in-command.");
        System.out.println("All 737 passengers are counting on you. No pressure.");
        return true;
    }

    // ── Cabin seat selection (Business / Premium) ──

    /**
     * Handles seat selection for Business class passengers.
     * Business class can only select middle seats: rows B and E.

     * Because research has shown that the middle seat is the most enjoyable,
     * provided you don't mind being sandwiched between two strangers for
     * several hours at 35,000 feet.
     */
    private boolean selectBusinessSeat(BusinessTicket ticket, Scanner scanner) {
        System.out.println("Business class: select a middle seat (rows B or E, columns 1-7).");

        // Check if any middle seats are still available
        if (!hasAvailableSeats(new char[]{'B', 'E'})) {
            System.out.println("All Business class (middle) seats are taken!");
            return false;
        }

        while (true) {
            System.out.print("Enter seat (e.g., B3): ");
            String input = scanner.nextLine().trim().toUpperCase();

            // Validate format
            if (!isValidSeatFormat(input)) {
                System.out.println("Invalid format. Enter a row letter and column number (e.g., B3).");
                continue;
            }

            char row = input.charAt(0);
            int col = input.charAt(1) - '0';

            // Business class: middle seats only (B and E rows)
            if (row != 'B' && row != 'E') {
                System.out.println("Business class can only select middle seats (rows B and E).");
                System.out.println("The super comfy middle seat — trust us, you'll love it.");
                continue;
            }

            int rowIndex = row - 'A';
            int colIndex = col - 1;

            // Check availability
            if (seats[rowIndex][colIndex]) {
                System.out.println("Seat " + input + " is already taken. Choose another.");
                continue;
            }

            // Door plug check (Business can't reach A5/F5, but check anyway for safety)
            checkDoorPlug(row, col);

            // Assign the seat
            seats[rowIndex][colIndex] = true;
            ticket.setSeat(input);
            System.out.println("Seat " + input + " assigned! Enjoy the middle seat experience.");
            return true;
        }
    }

    /**
     * Handles seat selection for Premium class passengers.
     * Premium can select aisle/window seats: rows A, C, D, F.
     * If the middle seat option was purchased, rows B and E are also valid.

     * Yes, some passengers pay $30 for Premium, then pay another $100
     * to downgrade themselves to a middle seat. We don't ask questions,
     * we just take the money.
     */
    private boolean selectPremiumSeat(PremiumTicket ticket, Scanner scanner) {
        boolean canPickMiddle = ticket.hasMiddleSeatOption();

        if (canPickMiddle) {
            System.out.println("Premium class: select any seat (rows A-F, columns 1-7).");
            System.out.println("(Middle seat option purchased — all rows available.)");
        } else {
            System.out.println("Premium class: select an aisle or window seat");
            System.out.println("(rows A, C, D, or F, columns 1-7).");
        }

        // Determine valid rows and check availability
        char[] validRows;
        if (canPickMiddle) {
            validRows = new char[]{'A', 'B', 'C', 'D', 'E', 'F'};
        } else {
            validRows = new char[]{'A', 'C', 'D', 'F'};
        }

        if (!hasAvailableSeats(validRows)) {
            System.out.println("No available seats for Premium class!");
            return false;
        }

        while (true) {
            System.out.print("Enter seat (e.g., A3): ");
            String input = scanner.nextLine().trim().toUpperCase();

            // Validate format
            if (!isValidSeatFormat(input)) {
                System.out.println("Invalid format. Enter a row letter and column number (e.g., A3).");
                continue;
            }

            char row = input.charAt(0);
            int col = input.charAt(1) - '0';

            // Check if row is valid for this passenger
            if (!isRowValid(row, validRows)) {
                if (row == 'B' || row == 'E') {
                    System.out.println("Middle seats require the middle seat option ($100).");
                    System.out.println("You chose not to purchase it. Bold. Stick with aisle/window.");
                } else {
                    System.out.println("Invalid row. Premium class seats are in rows "
                            + formatValidRows(validRows) + ".");
                }
                continue;
            }

            int rowIndex = row - 'A';
            int colIndex = col - 1;

            // Check availability
            if (seats[rowIndex][colIndex]) {
                System.out.println("Seat " + input + " is already taken. Choose another.");
                continue;
            }

            // Door plug disclaimer for seats A5 and F5
            checkDoorPlug(row, col);

            // Assign the seat
            seats[rowIndex][colIndex] = true;
            ticket.setSeat(input);
            System.out.println("Seat " + input + " assigned!");
            return true;
        }
    }

    // ═══════════════════════════════════════════════════════════════
    //  VALIDATION HELPERS
    // ═══════════════════════════════════════════════════════════════

    /**
     * Validates that the seat input is in correct format: one letter (A-F)
     * followed by one digit (1-7). For example: "B3", "F7", "A1".
     */
    private boolean isValidSeatFormat(String input) {
        if (input.length() != 2) {
            return false;
        }
        char row = input.charAt(0);
        char col = input.charAt(1);
        return (row >= 'A' && row <= 'F') && (col >= '1' && col <= '7');
    }

    /**
     * Checks whether the given row letter is in the list of valid rows.
     */
    private boolean isRowValid(char row, char[] validRows) {
        for (char valid : validRows) {
            if (row == valid) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns true if at least one seat is available in any of the given rows.
     */

    private boolean hasAvailableSeats(char[] validRows) {
        for (char row : validRows) {
            int rowIndex = row - 'A';
            for (int col = 0; col < 7; col++) {
                if (!seats[rowIndex][col]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Formats an array of row characters into a readable string.
     * e.g., {'A', 'C', 'D', 'F'} → "A, C, D, F"
     */

    private String formatValidRows(char[] rows) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows.length; i++) {
            sb.append(rows[i]);
            if (i < rows.length - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    // ═══════════════════════════════════════════════════════════════
    //  DOOR PLUG DISCLAIMER
    // ═══════════════════════════════════════════════════════════════

    /**
     * Checks if the selected seat is next to a door plug (A5 or F5).
     * If so, displays a legally dubious disclaimer blaming the passenger
     * for any door plug failures due to "bad vibes."

     * As with all door plugs on the 737 MAX 9, these are held onto
     * the plane with good vibes. Poltergeist Airways' legal team
     * (one intern with a law textbook) approved this disclaimer.
     */

    private void checkDoorPlug(char row, int col) {
        if ((row == 'A' || row == 'F') && col == 5) {
            System.out.println();
            System.out.println("  *** DOOR PLUG DISCLAIMER ***");
            System.out.println("  You have selected seat " + row + "5, which is located");
            System.out.println("  next to a door plug. As with all door plugs on the");
            System.out.println("  737 MAX 9, these are held onto the plane with good vibes.");
            System.out.println();
            System.out.println("  If the door plug blows out mid-flight, it is the fault");
            System.out.println("  of the passenger for having bad vibes.");
            System.out.println();
            System.out.println("  By selecting this seat, you accept full responsibility");
            System.out.println("  for maintaining positive energy at all times.");
            System.out.println();
        }
    }

}
