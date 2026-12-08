import java.util.*;

public class ProductMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(system.in);
        Product Laptop = new Product(
                "MacBook Pro 14 (M5)\"",
                1780.99,
                25);
        Product Router = new Product(
                "TP-Link Archer BE230",
                99.99,
                100);
        Product GameConsole = new Product(
                "Microsoft Xbox Series X",
                750,
                50);
        // Object array to keep the list of products
        Product[] productList = {Laptop, Router, GameConsole}, Cart;

        System.out.println("-----> Available Products <-----");
        for (product : productList)
            System.out.println(product.displayProductInfo);

        System.out.println("What")
    }
}
