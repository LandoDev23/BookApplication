import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
//abstract class used by PrintedBook and AudioBook
public abstract class Book implements BookInterface {
    private static final List<Book> allBooks = new ArrayList<>();


    protected String title;
    protected String author;
    protected String genre;
    protected double cost;
    protected String bookType;

    public Book(String t, String a, String g, double c, String b) {
        this.title = t;
        this.author = a;
        this.genre = g;
        this.cost = c;
        this.bookType = b;
        allBooks.add(this);
    }

    public String getAuthor() {//encapsulation with protected variables and getter methods
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public String getBookType() {
        return bookType;
    }

    public String getTitle() {
        return title;
    }

    public abstract double getCost();

    @Override
    public double getTotalCost() {
        double total = 0;
        for (Book book : allBooks) {
            total += book.getCost();
        }
        return total;
    }

    @Override
    public String numberBooksPerGenre() {
        StringBuilder result = new StringBuilder();
        List<String> done = new ArrayList<>();   // genres already counted

        for (Book book : allBooks) {
            String genre = book.getGenre();
            if (done.contains(genre)) { //checks if the genre has already been counted
                continue;
            }

            int count = 0;
            for (Book other : allBooks) {
                if (other.getGenre().equals(genre)) {
                    count++;
                }
            }

            result.append(genre).append(": ").append(count).append("\n");
            done.add(genre);
        }
        return result.toString();
    }

    public static boolean saveToFile() { //automatically saves the books to the file
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Book book : allBooks) {
                writer.println(book.toFileLine());
            }
            return true;
        } catch (IOException e) {
            System.out.println("Error saving file '" + FILE_NAME + "': " + e.getMessage());
            return false;
        }
    }

    public static void clearAllBooks() {
        allBooks.clear();
    }

    public static List<Book> getAllBooks() { //this method returns a copy of the list so that other classes have access
        return new ArrayList<>(allBooks);
    }
    abstract String toFileLine();
    //polymorphism shown with overiding methods
        @Override
        public String toString () {
            return "Title: " + title + ", Author: " + author + ", Genre: " + genre
                    + ", Cost: $" + String.format("%.2f", getCost()) + ", Type: " + bookType;
        }


    }
