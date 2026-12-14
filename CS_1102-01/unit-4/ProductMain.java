import java.util.Scanner;

public class ProductMain {
    static Scanner input = new Scanner(System.in);
    private static Product[] Cart; // Create empty cart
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
        int unit = 0;

        System.out.println("\tWelcome to our Store!");
        System.out.println("-----> Available Products <-----");
        printList(productList);
        // Ask if user wants to add Cart to cart
        System.out.println("Do you want to add a product to the cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine().trim().isEmpty()) {
            System.out.println("""
                    \tAction terminated!
                    Nothing to checkout in cart!
                    \tThank you for visiting our Store!""");
            // Release the object and free up memory
            productList = null;
            System.exit(0);
        }
        unit = userInput(productList);
        // Check if cart is empty
        if (Cart[0] == null)
        {
            System.out.println("Nothing to checkout in Cart");
            productList = null;
            Cart = null;
            System.exit(0);
        }
        Cart[0].addToCart(unit); // Example: add the first Cart to cart
        System.out.println("\t-----> Your Cart <-----");
        printList(Cart);
        
        // Check if cart is empty
        if (Cart == null || Cart[0] == null || Cart.length == 0) {
            System.out.println("Nothing to checkout in Cart");
            productList = null;
            Cart = null;
            System.out.println("Thank you for visiting our Store!");
            System.exit(0);
        }
        
        // Ask if user wants to remove product from cart
        System.out.println("Do you want to remove a product from the cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine().trim().isEmpty())
            System.out.println("\tAction terminated!");
        else {
            unit = userInput(Cart);
            if (unit > 0)
                Cart[0].removeFromCart(unit);
        }

        // Display the list of products in the cart
        System.out.println("-----> Products in Cart <-----");
        printList(Cart);
        // Calculate total price
        double totalPrice = 0;
        for (int i = 0; i < Cart.length; i++)
        {
            totalPrice += (Cart[i].Cart() * Cart[i].Price());
        }
        // Display Grand price
        System.out.println("Total price at checkout: $"+totalPrice);
        input.close(); // Close the scanner to prevent resource leak
        Cart = null;
        productList = null; // Release the object and free up memory

        System.out.println("\tThank you for visiting our Store!");
    }

    // Method to check user input
    public static int userInput(Product[] list) {
        int unit = 0;
        String entry;

        System.out.printf("""
                Which product? (Enter the Cart name or Index number).\n
                Example: enter '%s' or '%d'\n""", list[0].ProductName(), 1);

        while (true) {
            entry = input.nextLine().trim();
            if (entry.isEmpty()) {
                System.out.println("Action terminated!");
                return 0;
            }

            try { // If input can be parse to integer, then check if it is a valid index number
                int index = Integer.parseInt(entry) - 1;
                if (index >= 0 && index < list.length) {
                    // Add the selected product to the cart
                    Cart = new Product[]{list[index]};
                    break;
                }
                System.out.println("""
                    Invalid input! Please enter a valid product name in cart
                     or product index number!""");
                continue;
            } // If input cannot be parse to integer, then catch and check if it is a valid Cart name
            catch (NumberFormatException e) {
                boolean found = false;
                for (int index = 0; index < list.length; index++) {
                    if (entry.equalsIgnoreCase(list[index].ProductName())) {
                        // Add the selected product to the cart
                        Cart = new Product[]{list[index]};
                        found = true;
                        break;
                    }
                }
                if (found) // Stop outer loop if name found/matched
                    break;
                System.out.println("""
                    Invalid input! Please enter a valid product name in cart
                     or product index number!""");
            }
        }
        // Ask for number of unit
        System.out.printf("How many unit of %s? (%d in cart)\n[unit] ", Cart[0].ProductName(), Cart[0].Cart());
        while (true) {
            entry = input.nextLine().trim();
            if (entry.isEmpty()) {
                System.out.println("\tAction terminated!");
                return unit;
            }
            try {
                unit = Integer.parseInt(entry);
                if (unit <= 0) {
                    System.out.println("""
                        Unit can not be zero or negative!\n
                        \tAction terminated!""");
                    return 0;
                }
                return unit;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
    }
    
    // Method to print Cart list
    public static void printList(Product[] list) {
        for (int index = 0; index < list.length; index++) {
            System.out.printf("%d. ", index+1);
            list[index].displayProductInfo();
            System.out.println();
        }
    }
}
