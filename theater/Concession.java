package theater;

import java.util.*;

// Concession is an interface
// orderConcessions() sums the price of each Snack
public interface Concession {
    public default double orderConcessions(List<Snack> snacks) {
        double price = 0.0;

        for (Snack snack : snacks) {
            price += snack.getPrice();
        }

        return price;
    }
}
