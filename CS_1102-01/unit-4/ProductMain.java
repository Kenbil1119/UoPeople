import java.util.Scanner;
import java.util.Arrays;

public class ProductMain {
    static Scanner input = new Scanner(System.in);
    static Product[] Cart = new Product[0]; // Create empty cart
    static int product = 0;
    public static void main(String[] args) {
        Product[] productList = {
            new Product(
                    "MacBook Pro 14 (M5)\"",
                    1780.99,
                    25),
            new Product(
                    "TP-Link Archer BE230",
                    99.99,
                    100),
            new Product(                
                    "Microsoft Xbox Series X",
                    750,
                    50)
        };
        int unit = 0, length = 1;
        Product selectProduct;

        System.out.println("\tWelcome to our Store!");
        System.out.println("-----> Available Products <-----");
        printList(productList);
        // Ask if user wants to add product to the cart
        while (true) {
            if (Cart.length <= 0)
                System.out.println("Do you want to add a product to the cart?");
            else
                System.out.println("Do you want to add another product?");
            System.out.println("Press any key to continue or 'ENTER' to exit.");
            // If the user presses 'ENTER' without any input, exit the program
            if (input.nextLine().trim().isEmpty()) {
                System.out.println("\tAction terminated!");
                break;
            }
            Cart = Arrays.copyOf(Cart, length); // Create new array for Cart to increases size
            selectProduct = productInput(productList); // Get user input for the product
            if (selectProduct == null)
                continue;
            Cart[product] = selectProduct;
            Cart[product].addToCart(unitInput(Cart[product])); // Add the selected product unit to the cart
            length++;
            product++;
        } 

        // Check if cart is empty
        if (Cart == null || Cart.length == 0 || Cart[0] == null) {
            System.out.println("Nothing to checkout in Cart");
            System.out.println("\tThank you for visiting our Store!");
            productList = null;
            Cart = null;
            System.exit(0);
        }

        System.out.println("\t-----> Your Cart <-----");
        printList(Cart);
        
        // Ask if user wants to remove product from cart
        System.out.println("Do you want to modify or remove a product from the cart?");
        int modify = 0; // Track times of modification
        while (true) {
            if (modify > 0)
                System.out.println("Do you want to remove another product?");
            System.out.println("Press any key to continue or 'ENTER' to exit.");
            // If the user presses 'ENTER' without any input, exit the program
            if (input.nextLine().trim().isEmpty()) {
                System.out.println("\tAction terminated!");
                break;
            }
            selectProduct = productInput(Cart);
            unit = unitInput(selectProduct); // Get user input for product and unit
            selectProduct.removeFromCart(unit); // Remove unit from cart
            modify++;
            input.next(); // Clear buffer
        }

        // Display the list of products in the cart
        System.out.println("-----> Products in Cart <-----");     
        int index = 0, cart;
        String name;
        double total, price;
        for (Product product : Cart) {
            name = product.ProductName();
            cart = product.Cart();
            price = product.Price();
            total = cart * price;
            System.out.printf("%d. %s\n[cart] %d | [price] %.02f | [total] $%.02f\n", ++index, name, cart, price, total);
        }
        
        System.out.print("Total price at checkout: $");
        total = 0;
        for (Product product : Cart)
            total += product.Cart() * product.Price();
        System.out.println(total);
        
        input.close(); // Close the scanner to prevent resource leak
        // Release reference of Product objects
        Cart = null;
        productList = null;

        System.out.println("\tThank you for visiting our Store!");
    }

    // Method to ask user for product
    public static Product productInput(Product[] list) {
        String entry;

        System.out.printf("""
                Which product? (Enter the Cart name or Index number).
                Example: enter '%s' or '%d'\n""", list[0].ProductName(), 1);

        while (true) {
            entry = input.nextLine().trim();
            if (entry.isEmpty()) {
                System.out.println("Action terminated!");
                return null;
            }

            try { // If input can be parse to integer, then check if it is a valid index number
                int index = Integer.parseInt(entry) - 1;
                if (index >= 0 && index < list.length)
                    return (list[index]); // Return selected product
                 System.out.printf("""
                    Invalid input! Please enter a valid product name in the list
                     or product index number!
                     Example: enter '%s' or '%d'\n""", list[0].ProductName(), 1);
            } // If input cannot be parse to integer, then catch and check if it is a valid Cart name
            catch (NumberFormatException e) {
                for (int index = 0; index < list.length; index++)
                    if (entry.equalsIgnoreCase(list[index].ProductName()))
                        return (list[index]); // Return selected product
                System.out.printf("""
                    Invalid input! Please enter a valid product name in cart
                    or product index number!
                    Example: enter '%s' or '%d'\n""", list[0].ProductName(), 1);
            }
        }
    }
    
    // Ask for number of unit
    public static int unitInput(Product product) {
        String entry;
        int unit = 0;
        System.out.printf("How many unit of %s? (%d in cart)\n[unit] ", product.ProductName(), product.Cart());
        while (true) {
            entry = input.nextLine().trim();
            if (entry.isEmpty()) {
                System.out.println("\tAction terminated!");
                return unit;
            }
            try {
                unit = Integer.parseInt(entry);
                return unit;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }
    
    // Method to print Cart list
    public static void printList(Product[] list) {
        int i = 1;
        boolean duplicate = false;
        for (int index = 0; index < list.length; index++) {
            // Check for duplicate object in the list
            if (index != 0) {
                for (int priv = 0; priv < index; priv++) {
                    if (list[index].ProductName().equals(list[priv].ProductName())) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate)
                    continue; // Skip duplicate
            }
            System.out.printf("%d. ", i++);
            list[index].displayProductInfo();
            System.out.println();
        }
    }
}
