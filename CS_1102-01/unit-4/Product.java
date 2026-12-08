import java.util.*;
import java.math.BigDecimal;

public class Product {
    // Declare 3 private instance variables
    private final String productName;
    private final double price;
    private int quantity, addedUnit = 0;

    // Initializer constructor
    public Product(String name, double price, int availableUnit) {
        productName = name;
        this.price = price;
        quantity = availableUnit;
    }

    // Method to add unit of product to cart
    public int addToCart(int unit) {
        if (unit < 1)
            System.out.printf("Can not add 0 or negative unit to the cart!\n");
        if (unit > quantity)
            System.out.printf("Only %d-unit available!", quantity);
        else {
            addedUnit += unit;
            quantity -= unit;
            System.out.printf("%d-unit added to cart!\n\tCart contains %d-unit of %s\n", unit, addedUnit, productName);
        }
        return (addedUnit);
    }

    // Method to remove unit of product from cart
    public int removeFromCart(int unit) {
        if (unit < 1) {
            System.out.println("Unit to be remove from cart should be greater than 0!");
            System.out.printf("\t%d-unit in cart");
        }
        if (unit > addedUnit) {
            unit = addedUnit;
            // Return cart unit to quantity
            quantity += addedUnit;
            addedUnit -= unit; // Empty cart
            System.out.printf("Cart is now EMPTY!", quantity);
        }
        else {
            // Remove from cart
            addedUnit -= unit;
            // Add what is removed back to quantity
            quantity += unit;

            System.out.printf("%d-unit removed from cart!\n\tCart contains %d-unit of %s\n", unit, addedUnit, productName);
        }
        return (unit);
    }

    // Display Product information
    public void displayProductInfo() {
        System.out.println("Product Name: " + product);
        System.out.println("\t[Price] " + price);
        System.out.println("\t[Available] "+product "in stock: "+quantity);
        System.out.println(product+"\t[Cart] "+addedUnit);
    }
}
