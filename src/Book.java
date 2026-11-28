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

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isPrinted() {
        return isPrinted;
    }

    public String getTitle() {
        return title;
    }

    public abstract double getCost();

    @Override
    public double getTotalCost(){
        double total = 0;
        for(Book book : allBooks){
            total += book.getCost();
        }
        return total;
    }
    @Override
        public String numberBooksPerGenre() {
            String result = "";
            List<String> done = new ArrayList<>();   // genres already counted

            for (Book book : allBooks) {
                String genre = book.getGenre();
                if (done.contains(genre)) {
                    continue;
                }

                int count = 0;
                for (Book other : allBooks) {
                    if (other.getGenre().equals(genre)) {
                        count++;
                    }
                }

                result += genre + ": " + count + "\n";
                done.add(genre);
            }
            return result;
        }


}
