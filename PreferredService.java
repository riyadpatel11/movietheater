import java.util.Arrays;
import java.util.List;

// Preferred service customer can get access to after upgrading
public class PreferredService implements CustomerService {
    public static final double UPGRADE_PRICE = 24.99;
    public static final double DISCOUNT_RATE = 0.1;

    private static final List<String> BENEFITS = Arrays.asList("Browse and search movies", "Book tickets online",
        "10% off tickets", "Free cancellation");

    public String getTierName() {
        return "Preferred";
    }

    // no discounts
    public double getDiscountRate() {
        return DISCOUNT_RATE;
    }

    public boolean hasFreeCancellation() {
        return true;
    }

    public List<String> getBenefits() {
        return BENEFITS;
    }
}
