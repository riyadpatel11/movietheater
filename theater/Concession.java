package theater;

import java.util.*;

public interface Concession {
    public default double orderConcessions(List<Snack> snacks) {
        double price = 0.0;

        for (Snack snack : snacks) {
            price += snack.getPrice();
        }

        return price;
    }
}
