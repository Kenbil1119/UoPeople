public class OrderManagementMain {
    public static void main(String[] args) {
        // Create three customers Order management system
        OrderManagement customer1 = new OrderManagement("John");
        OrderManagement customer2 = new OrderManagement("Stellar");
        OrderManagement customer3 = new OrderManagement("Usman");

        // Add Product(s) to each system
        customer1.orderList.add(new Order("Toilet Roll", 50, 12));
        customer2.orderList.add(new Order("Ring Light", 10, 20));
        customer2.orderList.add(new Order("Florescent Bulb", 5, 10));
        customer3.orderList.add(new Order("Florescent Bulb", 10, 10));
        customer3.orderList.add(new Order("Kitchen Utensil", 1, 49.99));
        customer3.orderList.add(new Order("Air Fryer", 1, 78.9));

        // Display Order of each system
        customer1.displayOrder();
        customer2.displayOrder();
        customer3.displayOrder();

        // Clear reference
        customer1.clear();
        customer2.clear();
        customer3.clear();
    }
}
