public class Test {
    public static void main(String[] args)
    {
        String[] bookInfo = {
            "Java for Dummies",
            "Burd. B",
            "2022",
            "10"};
        RecordBook newBook = new RecordBook(bookInfo);
        newBook.printTitle();
    }
}
