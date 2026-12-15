package ticketing;

import java.io.Serializable;
import java.util.*;

import bookable.*;
import customer.Customer;
import theater.Snack;

/*
 * Ticket: Represents a customer's reservation for a specific seat at a screening.
 * Stores the ticket ID, price, status, customer, screening, reserved seat, and
 * any associated snacks. Provides methods to retrieve ticket details, update
 * its status, and check whether it is still valid.
*/
public class Ticket implements Serializable {
    private final int ticketID;
    private final double price;
    private TicketStatus status;
    
    private Customer customer;
    private Screening screening;
    private Bookable bookable;
    private List<Snack> snacks;

    public Ticket(int ticketID, double price, TicketStatus status, Customer customer, Screening screening, Bookable bookable, List<Snack> snacks) {
        this.ticketID = ticketID;
        this.price = price;
        this.status = status;
        this.customer = customer;
        this.screening = screening;
        this.bookable = bookable;
        this.snacks = snacks;
    }

    //getters
    public int getTicketID () { return ticketID; }
    public double getPrice () { return price; }
    public TicketStatus getTicketStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public Screening getScreening() { return screening; }
    public Bookable getBookable() { return bookable; }
    public List<Snack> getSnacks() { return snacks; }

    public void updateStatus(TicketStatus status) { 
        this.status = status; 
    }

    public boolean isValid() {
        return status != TicketStatus.CANCELLED && !screening.hasStarted();
    }

    public String toString() {
        String message = ticketID + " is " + status + ". \nName: " + customer.getName() + " \nTheater: "
                + screening.getTheater() + " \nTime: " + screening.getShowTime();
        return message;
    }
}
