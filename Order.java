import java.util.Arrays;
import java.util.Objects;

class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Заказ{покупатель='" + customer + "', товары=" + Arrays.toString(basket) + "}";
    }

    public boolean equals(Order other) {
        if (other == null) return false;
        if (!Objects.equals(this.customer, other.customer)) return false;
        if (this.basket == null && other.basket == null) return true;
        if (this.basket == null || other.basket == null) return false;
        if (this.basket.length != other.basket.length) return false;

        for (int i = 0; i < this.basket.length; i++) {
            Product p1 = this.basket[i];
            Product p2 = other.basket[i];
            if (p1 == null && p2 == null) continue;
            if (p1 == null || p2 == null) return false;
            if (!p1.equals(p2)) return false;
        }
        return true;
    }
}
