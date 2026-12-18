package constructors;

import java.util.*;

public class Shelf {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int n; 
        String[][] bookList;
        String[] bookInfo = new String[4];

        while (true) {
            System.out.println("How many books available for recording? ");
            if (input.hasNextInt()) {
                n = input.nextInt();
                if (n > 0) {
                    System.out.println("\tReady to record the books in shelf");
                    break;
                }
                System.out.println("Input number greater than 0");
            }
            System.out.println("\tInvalid Input!\nPlease, input a valid whole number!");
        }
        /**
         * Four input field (info) for each book.
         * In the order:
         *      Book Title
         *      Author Name
         *      Year of Publication
         *      Qunatity Available
         */
        bookList = new String[n][4];
        // Start outer loop to iterate for n - 1
            int entered = 0; // Start counter for each inputs
            // Start inner loop to iterate for 4 - 1
                // Read input in the above order into a 1D array: bookInfo
            // Copy bookInfo into bookList
            System.out.printf("\tBook %d recorded!\n", entered++);

        System.out.println("\tReady to record the books in shelf");
        System.out.println("\t\t. . .\t. . . \t. . .");


        input.close(); // Close scanner
    }
    // Loop for user inputs follows

}
