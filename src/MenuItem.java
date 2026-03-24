import java.util.Objects;

public class MenuItem {
    private String code;
    private String name;
    private double price;
    private String category;
    private static int productCount = 0;

    public MenuItem(String code, String name, double price, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.category = category;
        productCount++;
    }

    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }


    public static int getProductCount() {
        return productCount;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - $%.2f", code, name, category, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        MenuItem menuItem = (MenuItem) obj;

        return Objects.equals(code, menuItem.code);
    }
}
