package ticketing;

public class Ticket {
    private final int ticketID;
    private final int price;
    private TicketStatus status;
    
    private Customer customer;
    private Screening screening;
    private Bookable bookable;

    public Ticket(int ticketID, int price, TicketStatus status, Customer customer, Screening screening, Bookable bookable) {
        this.ticketID = ticketID;
        this.price = price;
        this.status = status;
        this.customer = customer;
        this.screening = screening;
        this.bookable = bookable;
    }

    //getters
    public int getTicketID () { return ticketID; } //should be static?
    public int getPrice () { return price; }
    public TicketStatus getTicketStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public Screening getScreening() { return screening; }
    public Bookable getBookable() { return bookable; }

    
}
