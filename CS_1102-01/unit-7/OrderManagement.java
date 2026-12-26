import java.util.ArrayList;

public class OrderManagement {
    protected String customerName;
    ArrayList<Order> orderList = new ArrayList<>();

    // Initailizer Constructor
    public OrderManagement(String customerName) {
        this.customerName = customerName;
    }

    public OrderManagement() {
        customerName = "";
    }

    // Setter method
    public void setCustomerName(String name) {
        customerName = name;
    }
    
    // Getter method
    public String getCustomerName() {
        return customerName;
    }

    // Order list Display Method
    public void displayOrder() {
        int i = 1;

        System.out.println("\t===== "+customerName+" Order =====");
        System.out.printf("\tItem Name\tQuantity (price/1) TotalPrice\n");
        for (Order item : orderList) {
            System.out.printf("%d. %15s", i++, item.name);
            System.out.printf("\t%4d\t", item.quantity);
            System.out.printf(" ($%.02f)  $%.02f\n", item.price, item.price * item.quantity);
        }
    }

    // Clear all references created method
    public void clear() {
        orderList = null;
    }
}
