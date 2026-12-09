import java.util.Arrays;
import java.util.Scanner;

public class ProductMain {
    static Scanner input = new Scanner(System.in);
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
        }, Cart = new Product[0];
        // Object array to keep the list of products
        int index, action = 0;

        System.out.println("-----> Available Products <-----");
        printList(productList);
        // Ask if user wants to add product to cart
        System.out.println("Do you want to add a product to cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine() == "") {
            System.out.println("""
                    \tAction terminated!
                    Nothing to checkout in cart!
                    \tThank you for visiting our Store!""");
            // Release the object and free up memory
            productList = null;
            Cart = null;
            System.exit(0);
        }
        action++; // Increment action to indicate that the user wants to add a product to the cart
        Cart = Arrays.copyOf(Cart, action);
        Cart[action - 1] = AddToCart(productList); // Example: add the first product to cart
        
        // Check if cart is empty
        if (Cart == null)
        {
            System.out.println("Nothing to checkout in Cart")
        }
        System.out.println("-----> Your Cart <-----");
        printList(Cart);
        // Ask if user wants to remove product from cart
        System.out.println("Do you want to remove a product from the cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine() == null)
            System.out.println("\tAction terminated!");
        else
            RemoveFromCart(Cart); // Example: remove the first product from cart


        // Display the list of products in the cart
        System.out.println("-----> Products in Cart <-----");
        printList(Cart);
        input.close(); // Close the scanner to prevent resource leak
        productList = null; // Release the object and free up memory
    }

    // method to ask user for adding product in to cart
    public static Product AddToCart(Product[] productList) {
        int index;
        Product product = new Product();
        System.out.printf("""
                What do you want to add to cart? (Enter the product name or Index number).\n
                Example: enter %s or %d\n""", productList[0].productName, 1);
        // Read user input for product selection
        while (true) {
            // Chechk if user press 'ENTER' without any input to exit the program
            input.next(); // Clear buffer
            if (input.nextLine() == "") {
                System.out.println("\tAction terminated!");
                return (null);
            }
            for (index = 0; index < productList.length; index++) {
                if (input.nextLine().equalsIgnoreCase(productList[index].productName) || input.nextInt() == (index+1)) {
                    // Set product
                    product = productList[index];
                    break;
                }
            }
            // check if no match found
            if (product != null)
                break;
            System.out.println("Invalid input! Please enter a valid product name or product index number.");
            input.next(); // Clear the invalid input
        }
        // Ask user for the number of units to add to the cart
        System.out.printf("How many unit of %s do you want to add to cart?\n", product.productName);
        int action = 1;
        // Check if the user input is a valid integer and accept by addToCart() method
        while (action != 0) {
            // Chechk if user press 'ENTER' without any input to exit the program
            if (input.nextLine() == null) {
                System.out.println("Action terminated!");
                return (null);
            }
            if (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a whole number.");
                input.next(); // Clear the invalid input
            } else
                action = product.addToCart(input.nextInt()); // Add the product to the cart
        }
        return (product);
    }

    // Method to remove product from the cart
    public static Product RemoveFromCart(Product[]productList) {
        int index;
        Product product = new Product();

        System.out.println("Do you want to remove a product from the cart?");
        System.out.println("Press any key to continue or 'ENTER' to exit.");
        // If the user presses 'ENTER' without any input, exit the program
        if (input.nextLine() == "") {
            System.out.println("Action terminated!");
            return (null);
        }
        // Continue any inputs before 'ENTER' key
        System.out.printf("""
                Which product? (Enter the product name or Index number).\n
                Example: enter %s or %d\n""", productList[0].productName, 1);
        // Read user input for product selection
        while (true) {
            // Chechk if user press 'ENTER' without any input to exit the program
            if (input.nextLine() == "") {
                System.out.println("Action terminated!");
                return (null);
            }
            for (index = 0; index < productList.length; index++) {
                if (input.nextLine().equalsIgnoreCase(productList[index].productName) || input.nextInt() == index+1) {
                    product = productList[index]; // Set user input to product
                    break;
                }
            }
            if (product != null)
                break;
            System.out.println("Invalid input! Please enter a valid product name or product index number.");
            input.next(); // Clear the invalid input
        }
        // Ask user for the number of units to remove from the cart
        System.out.printf("How many unit of %s do you want to remove from cart?", product.productName);
        int action = 1;
        // Check if the user input is a valid integer and accept by addToCart() method
        while (action != 0) {
            // Chechk if user press 'ENTER' without any input to exit the program
            if (input.nextLine() == "") {
                System.out.println("\tAction terminated!");
                return (null);
            }
            if (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a whole number.");
                input.next(); // Clear the invalid input
            } else
                action = product.removeFromCart(input.nextInt()); // Remove the product from the cart
        }
        return (product);
    }

    // Method to print product list
    public static void printList(Product[] list) {
        for (index = 0; index < list.length; index++) {
            System.out.printf("%d. ", index+1);
            list[index].displayProductInfo();
            System.out.println();
        }
    }
}
