package ticketing;

import java.io.Serializable;

import bookable.*;
import customer.Customer;

public class Ticket implements Serializable {
    private final int ticketID;
    private final double price;
    private TicketStatus status;
    
    private Customer customer;
    private Screening screening;
    private Bookable bookable;

    public Ticket(int ticketID, double price, TicketStatus status, Customer customer, Screening screening, Bookable bookable) {
        this.ticketID = ticketID;
        this.price = price;
        this.status = status;
        this.customer = customer;
        this.screening = screening;
        this.bookable = bookable;
    }

    //getters
    public int getTicketID () { return ticketID; }
    public double getPrice () { return price; }
    public TicketStatus getTicketStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public Screening getScreening() { return screening; }
    public Bookable getBookable() { return bookable; }

    public void updateStatus(TicketStatus status) { 
        this.status = status; 
    }

    public boolean isValid() {
        return status != TicketStatus.CANCELLED && !screening.hasStarted();
    }

    public String toString() {
        String message = ticketID + " is " + status + ". \nName: " + customer.getName() + " \nTheater: " + screening.getTheater() + " \nTime: " + screening.getShowTime();
        return message;
    }
}
