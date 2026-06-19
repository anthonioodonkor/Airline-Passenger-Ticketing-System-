package poltergeist_tickets;

/**
 * Entry point for the Poltergeist Airways ticketing system.
 *
 * This class exists solely to contain the main method, which creates
 * a TicketMenu and lets it run. Think of it as the airport terminal doors —
 * it gets you inside, but the real chaos is happening at the gate.
 *
 * Main() is the only static method in the
 * entire application. Everything else is instantiated, because at
 * Poltergeist Airways, we believe in objects — even if we don't
 * believe in hiring pilots.
 */

public class Main {

    public static void main(String[] args) {
        TicketMenu menu = new TicketMenu();
        menu.run();
    }


}
