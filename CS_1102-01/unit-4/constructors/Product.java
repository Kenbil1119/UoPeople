package constructors;

public class Product {
    // Declare 3 private instance variables
    private final String productName;
    private final double price;
    private int quantity;
    private int cart = 0; // additional variabkr for tracking cart units. 

    // Initializer constructor
    public Product(String name, double price, int availableUnit) {
        productName = name;
        this.price = price;
        quantity = availableUnit;
    }

    // Empty Initializer constructor
    public Product() {
        productName = "";
        price = 0;
        quantity = 0;
    };

    // Product name getter method
    public String ProductName() {
        return this.productName;
    }
    // Price getter method
    public double Price() {
        return this.price;
    }
    // Quantity  getter method
    public int Quantity() {
        return this.quantity;
    }
    // cart name getter
    public int Cart() {
        return cart;
    }

    // Method to add unit of product to cart
    public int addToCart(int unit) {
        // Catch invalid input
        if (unit < 1) {
            System.out.printf("Can not add 0 or negative unit to the cart!\n");
            return (-1);
        }
        if (unit > quantity) {
            System.out.printf("Only %d-unit available!", quantity);
            return (-1);
        }
        cart += unit;
        quantity -= unit;
        System.out.printf("%d-unit added to cart!\n\tCart contains %d-unit of %s\n", unit, cart, productName);
        return (0);
    }

    // Method to remove unit of product from cart
    public int removeFromCart(int unit) {
        if (unit < 1) {
            System.out.println("Unit to be removed from cart should be greater than 0!");
            System.out.printf("\t%d-unit in cart", cart);
            return (-1);
        }
        if (unit > cart) {
            // Return cart unit to quantity
            quantity += cart;
            cart = 0; // Empty cart
            System.out.printf("Cart is now EMPTY!\n");
            return (0);
        }
        // Remove from cart
        cart -= unit;
        quantity += unit; // Add what is removed back to quantity
        System.out.printf("%d-unit removed from cart!\n\tCart contains %d-unit of %s\n", unit, cart, productName);
        return (0);
    }

    // Display Product information
    public void displayProductInfo() {
        System.out.println("Product Name: " + productName);
        System.out.printf("Price: [$%.2f] | Available: [%d]\n", price, quantity);
    }
}
