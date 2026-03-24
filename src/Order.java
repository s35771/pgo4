import java.util.ArrayList;
import java.util.List;

public class Order {
    private final CafeCustomer customer;
    private final List<MenuItem> items = new ArrayList<>();
    private boolean paid = false;

    public Order(CafeCustomer customer) {
        this.customer = customer;
    }

    public void addItem(MenuItem item) {
        if (paid) {
            throw new IllegalStateException("Cannot add items to a paid order");
        }
        if (item != null) {
            items.add(item);
        }
    }

    public double calculateTotal() {
        double sum = 0.0;
        for (MenuItem mi : items) {
            sum += mi.getPrice();
        }
        return sum;
    }

    public int countItems() {
        return items.size();
    }

    public void markAsPaid() {
        this.paid = true;
    }

    public boolean isPaid() {
        return paid;
    }

    @Override
    public String toString() {
        String status = paid ? "PAID" : "UNPAID";
        return "Order{" +
                "customer=" + customer +
                ", items=" + items.size() +
                ", total=" + String.format("%.2f", calculateTotal()) +
                ", status=" + status +
                '}';
    }
}
