package theater;

import java.util.*;

public interface Delivery {
    public static final double deliveryFee = 3.0;

    public default double orderDelivery(List<Snack> snacks) {
        double price = 0.0;

        for (Snack snack : snacks) {
            price += snack.getPrice();
        }

        return price + deliveryFee;
    }
}
