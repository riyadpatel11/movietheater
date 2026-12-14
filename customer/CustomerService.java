package customer;

import java.io.Serializable;
import java.util.List;

// Interface for a level of service a customer gets in our system.
// Each Customer holds a CustomerService object that corresponds to a certain level of benefits.
// By default, Customer has BasicService which can be upgraded to PreferredService (Strategy pattern).
// Facilitates addition of new tiers: they should all implement this interface
public interface CustomerService extends Serializable {

    // return the name of the tier corresponding to the services the customer receives (for GUI)
    String getTierName();

    // discount rate provided on tickets
    double getDiscountRate();

    // whether the tier gives option to cancel and get full refund
    boolean hasFreeCancellation();

    // list of benefits for GUI
    List<String> getBenefits();

    // default method to calculate final price of a ticket after applying the discount
    default double calculateTicketPrice(double basePrice) {
        return basePrice * (1 - getDiscountRate());
    }
}
