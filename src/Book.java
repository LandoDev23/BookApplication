import java.util.ArrayList;
import java.util.List;

public abstract class Book implements BookInterface {
    private static final List<Book> allBooks = new ArrayList<>();


    protected String title;
    protected String author;
    protected String genre;
    protected double cost;
    protected boolean isPrinted;

    public Book(String t, String a, String g, double c, boolean i){
        this.title = t;
        this.author = a;
        this.genre = g;
        this.cost = c;
        this.isPrinted = i;
        allBooks.add(this);
    }

    public abstract double getCost();

    public double getTotalCost(){
        double total = 0;
        for(Book book : allBooks){
            total += book.getCost();
        }
        return total;
    }

}
