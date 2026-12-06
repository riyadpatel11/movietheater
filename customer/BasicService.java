package customer;

import java.util.Arrays;
import java.util.List;

// Basic default service every new customer has access to. Implements CustomerService
public class BasicService implements CustomerService {
    private static final List<String> BENEFITS = Arrays.asList("Browse and search movies", "Book tickets online");

    public String getTierName() {
        return "Basic";
    }

    // no discounts
    public double getDiscountRate() {
        return 0.0;
    }

    public boolean hasFreeCancellation() {
        return false;
    }

    public List<String> getBenefits() {
        return BENEFITS;
    }
}
