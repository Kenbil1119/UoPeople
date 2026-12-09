import java.util.Scanner;

public class ProductMain {
    static Scanner input = new Scanner(System.in);
    static Product Cart; // Create empty cart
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
        if (input.nextLine() == "") {
            System.out.println("""
                    \tAction terminated!
                    Nothing to checkout in cart!
                    \tThank you for visiting our Store!""");
            // Release the object and free up memory
            productList = null;
            System.exit(0);
        }
        else
            unit = userInput(productList);
        Cart.addToCart(unit); // Example: add the first Cart to cart
        
        // Check if cart is empty
        if (Cart == null)
        {
            System.out.println("Nothing to checkout in Cart");
            productList = null;
            Cart = null;
            System.exit(0);
        }
        System.out.println("-----> Your Cart <-----");
        Cart.displayProductInfo();
        // Ask if user wants to remove Cart from cart
        System.out.println("Do you want to remove a product from the cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine() == "")
            System.out.println("\tAction terminated!");
        else {
            unit = userInput(productList);
            Cart.removeFromCart(unit); // Example: remove the first Cart from cart
        }

        // Display the list of products in the cart
        System.out.println("-----> Products in Cart <-----");
        Cart.displayProductInfo();
        input.close(); // Close the scanner to prevent resource leak
        Cart = null;
        productList = null; // Release the object and free up memory
    }

    // Method to check user input
    public static int userInput(Product[] list) {
        int index;
        String entry;

        System.out.printf("""
                Which product? (Enter the Cart name or Index number).\n
                Example: enter '%s' or '%d'\n""", list[0].productName, 1);
        // Read user input for Cart selection
        while (true) {
            input.next(); // Clear bufferi
            entry = input.nextLine();
            // Chechk if user press 'ENTER' without any input to exit the program
            if (entry.isEmpty()) {
                System.out.println("Action terminated!");
                return (0);
            }
            try {
                for (index = 0; index < list.length; index++)
                    if (entry.equalsIgnoreCase(list[index].productName) || Integer.parseInt(entry) == index+1) {
                        Cart = list[index]; // Set user input to product
                        break;
                    }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid Cart name or product index number.");
                continue; // Prompt user again for input
            }
            break;
        }
        
        // Ask user for the number of units to remove from the cart
        System.out.printf("How many unit of %s?", Cart.productName);
        int unit = 0;
        // Check if the user input is a valid integer and accept by addToCart() method
        while (true) {
            input.next(); // Clear buffer
            try {
                unit = input.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a whole number.");
                continue;
            }
            // Chechk if user press 'ENTER' without any input to exit the program
            if (unit == 0) {
                System.out.println("\tAction terminated!");
                return (unit);
            }
            break;
        }   
        return (unit);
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
