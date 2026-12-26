public class Order extends OrderManagement{
    protected final String name;
    protected int quantity;
    protected double price;

    // Intializer constructor
    public Order(String productName, int quantity, double price) {
        name = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Setter method
    public void changeQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void changePrice(double price) {
        this.price = price;
    }

    // Getter method
    public String getProductName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getPrice() {
        return price;
    }
}
