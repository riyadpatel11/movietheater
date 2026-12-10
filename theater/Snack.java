package theater;

import java.io.Serializable;

public class Snack implements Serializable {
    private String name;
    private double price;

    public Snack(String name, double price) {
        setName(name);
        setPrice(price);
    }

    public Snack() {
        this("Snack", 9.99);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0.0) {
            price = 0.0;
        }

        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
