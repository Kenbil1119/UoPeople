import java.util.*;

public class Shelf {
    public static void main(String[], args)
    {
        Scanner input = new Scanner(system.in);
        int n; 
        String[][] bookList;
        String[] bookInfo = new String[4];

        System.out.println("\tReady to record the books in shelf");
        while (true) {
            System.out.printn("How many books available for recording? ");
            if (input.hasNextInt()) {
                n = input.nextInt();
                break;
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
            // Create Counter: int entered = 0;
            // Start inner loop to iterate for 4 - 1
                // Read input in the above order into a 1D array: bookInfo
            // Copy bookInfo into bookList
            System.out.printf("\tBook %d recorded!\n", counter++);

        System.out.println("\tReady to record the books in shelf");
        System.out.println("\t\t. . .\t. . . \t. . .");


    }
    // Loop for user inputs follows
    //
}
