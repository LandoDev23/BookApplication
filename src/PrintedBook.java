import java.util.ArrayList;
import java.util.List;

public class PrintedBook extends Book{ //this is class inheritance from Book.java
    public int pages;
    private static final double COST_PER_PAGE = 0.50;

    public int getPages() {
        return pages;
    }

    public PrintedBook(String title, String author, String genre, String bookType, double cost, int pages) {
        super(title, author, genre, cost, bookType);
        this.pages = pages;

    }
    @Override
    public double getCost(){
        return pages * COST_PER_PAGE;
    }

    public static double getAveragePages() {
        int totalPages = 0;
        int count = 0;

        for (Book book : Book.getAllBooks()) {
            if (book instanceof PrintedBook) {
                totalPages += ((PrintedBook) book).getPages();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }
        return (double) totalPages / count;
    }
    public static double getTotalPrintedCost() {
        double total = 0;
        for (Book book : Book.getAllBooks()) {
            if (book instanceof PrintedBook) {
                total += book.getCost();
            }
        }
        return total;
    }
    @Override
    protected String toFileLine() {
        return title + "," + author + "," + genre + "," + this.getBookType() + "," +
                this.getPages() + "," + "null" +"," + cost;
    }

    @Override
    public String toString() {
        return super.toString() + ", Pages: " + pages;
    }
    public static void displayLastThree() {
        List<Book> printed = new ArrayList<>(); //creates a list of book objects that are printed book types
        for (Book book : Book.getAllBooks()) {
            if (book instanceof PrintedBook) {
                printed.add(book);
            }
        }

        if (printed.isEmpty()) {
            System.out.println("No printed books have been added."); //if there are printed books added
            return;
        }

        int start = Math.max(0, printed.size() - 3);
        System.out.println("---- Last Three Printed Books ----"); //prints the info of the last 3 books
        for (int i = start; i < printed.size(); i++) {
            System.out.println(printed.get(i));
        }
    }
}
