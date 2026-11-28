import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookApplication {
    private static final Scanner scnr = new Scanner(System.in); //a constant scanner to avoid and troubles
    static void main() {
        Scanner scnr = new Scanner(System.in);
        boolean running = true;

        while(running){
            //reloads the book list after every iteration to account for changes
            List<Book> books = loadBooks();
            displayChoices();
            String choice = scnr.nextLine().trim();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    searchBooks(books);
                    break;
                case "3":
                    sortBooks(books);
                    break;
                case "4":
                    displayStatistics(books);
                    break;
                case "5":
                    saveAndLoad(books);
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 5.");


            }
        }
    }
    private static void saveAndLoad(List<Book> books) {


        System.out.print("S = save data to the file, L = load data from the file: ");
        String choice = scnr.nextLine().trim();

        if (choice.equalsIgnoreCase("S")) { //saves the data
            if (Book.saveToFile()) {
                System.out.println("Saved " + books.size() + " book(s) to " + BookInterface.FILE_NAME);
            }
        } else if (choice.equalsIgnoreCase("L")) {//loads datat from file
            List<Book> loaded = loadBooks();
            System.out.println("Loaded " + loaded.size() + " book(s) from " + BookInterface.FILE_NAME);
            if (!loaded.isEmpty()) {
                loaded.get(0).displayAllBooks();
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }
    private static void displayStatistics(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books stored, so there are no statistics yet.");
            return;
        }

        Book any = books.get(0);   // any book can be used to call the interface methods

        System.out.println("---- Statistics ----");
        System.out.println("Total books: " + books.size());
        System.out.print("Books per genre:\n" + any.numberBooksPerGenre()); //all the statistics
        System.out.println("Total cost of all books: $" + String.format("%.2f", any.getTotalCost()));
        System.out.println("Average pages (printed books): "
                + String.format("%.1f", PrintedBook.getAveragePages()));
        System.out.println("Total cost of printed books: $"
                + String.format("%.2f", PrintedBook.getTotalPrintedCost()));
        PrintedBook.displayLastThree();
        System.out.println("Average minutes (Audio books): "
                + String.format("%.1f", AudioBook.getAverageMinutes()));
        System.out.println("Total cost of Audio books: $"
                + String.format("%.2f", AudioBook.getTotalAudioCost()));
        AudioBook.displayLastThree();
    }
    private static void sortBooks( List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books to sort.");
            return;
        }
        System.out.println("Sort by: 1. Title   2. Author   3. Cost");
        System.out.print("Enter your choice: ");
        String choice = scnr.nextLine().trim();

        List<Book> sorted = new ArrayList<>(books);   // sort a copy; file order stays unchanged

        switch (choice) {
            case "1":
                sorted.sort((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle())); //sorts list using List.sort
                for (Book book : sorted) {
                    System.out.println(book.getTitle());
                }
                break;
            case "2":
                sorted.sort((a, b) -> a.getAuthor().compareToIgnoreCase(b.getAuthor()));
                for (Book book : sorted) {
                    System.out.println(book.getAuthor());
                }
                break;
            case "3":
                sorted.sort((a, b) -> Double.compare(a.getCost(), b.getCost()));
                for (Book book : sorted) {
                    System.out.println(book.getCost());
                }
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }



    }
    private static void searchBooks(List<Book> books) {
        System.out.print("Enter a title, author or genre to search for: ");
        String keyword = scnr.nextLine().trim().toLowerCase();
//gets keyword
        if (keyword.isEmpty()) {
            System.out.println("Search text cannot be blank.");
            return; //validates keyword
        }
        //searches through each book
        int found = 0;
        for (Book book : books) {
            if (matchesSearch(keyword, book)) {
                System.out.println(book);
                found++;
            }
        }

        if (found == 0) {
            System.out.println("No books matched '" + keyword + "'.");
        }
    }

    private static boolean matchesSearch(String keyword, Book book) { //searching method
        String text = (book.getTitle() + " " + book.getAuthor() + " " + book.getGenre()).toLowerCase();

        if (text.contains(keyword)) {
            return true;                          // exact or partial match
        }

        String[] bookWords = text.split("\\s+");

        for (String searchWord : keyword.split("\\s+")) {
            if (searchWord.length() < 3) {
                continue;                         // too short to compare
            }
            String start = searchWord.substring(0, 3);
            for (String bookWord : bookWords) { //partial match that checks if  the first 3 of keyword start the same as title
                if (bookWord.startsWith(start)) {
                    return true;
                }
            }
        }
        return false;
    }
    private static void addBook() { //add book function


        System.out.print("Book type (P = printed, A = audio): "); //see if printed or audio
        String type = scnr.nextLine().trim();
        boolean printed = type.equalsIgnoreCase("P");
        if (!printed && !type.equalsIgnoreCase("A")) {
            System.out.println("Invalid type. Book not added.");
            return;
        }

        System.out.print("Title: ");
        String title = scnr.nextLine().trim(); //gets info for constructor
        System.out.print("Author: ");
        String author = scnr.nextLine().trim();
        System.out.print("Genre: ");
        String genre = scnr.nextLine().trim();

        if (!isValidText(title) || !isValidText(author) || !isValidText(genre)) { //input validation for strings
            System.out.println("Title, author and genre cannot be blank or contain commas. Book not added.");
            return;
        }

        try {
            System.out.print("Cost: $"); //input validation for the integers
            double cost = Double.parseDouble(scnr.nextLine().trim());
            if (cost < 0) {
                System.out.println("Cost cannot be negative. Book not added.");
                return;
            }

            if (printed) {
                System.out.print("Number of pages: ");
                int pages = Integer.parseInt(scnr.nextLine().trim());
                if (pages <= 0) {
                    System.out.println("Pages must be greater than 0. Book not added.");
                    return;
                }
                new PrintedBook(title, author, genre, "Printed", cost, pages);   // registers itself in Book
            } else {
                System.out.println("Number of Minutes: ");
                int minutes = Integer.parseInt(scnr.nextLine().trim());
                if (minutes <= 0) {
                    System.out.println("Minutes must be greater than 0. Book not added.");
                    return;
                }
                new AudioBook(title, author, genre, "Audio", cost, minutes);            // registers itself in Book
            }

            Book.saveToFile();   // write the updated list to the file
            System.out.println("Book added and saved.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Book not added.");
        }

    }
    public static void displayChoices(){ //displays cli menu
        String choiceBox =
                """
                   
                   1. Add Book
                   2. Search Books
                   3. Sort Books
                   4. Display Stats
                   5. Save or Load Data
                   0: Exit""";
        System.out.println(choiceBox);
        System.out.println("Enter in your choice: ");
    }
    private static List<Book> loadBooks() { //loads the books into an array list
        Book.clearAllBooks();   // forget the old objects so reloading doesn't create duplicates

        List<Book> books = new ArrayList<>();
        File file = new File(BookInterface.FILE_NAME);

        // A missing file just means no books yet; it is created on the first save
        if (!file.exists()) {
            return books;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] p = line.split(","); //turns it into a list
                try {
                    String title = p[0];
                    String author = p[1];
                    String genre = p[2];
                    String type = p[3];
                    int pages = 0;
                    if (!p[4].equals("null")){ //skips over null depending on type
                        pages = Integer.parseInt(p[4]);
                    }
                    int minutes = 0;
                    if (!p[5].equals("null")){
                        minutes = Integer.parseInt(p[5]);
                    }
                    double cost = Double.parseDouble(p[6]);


                    if (type.equalsIgnoreCase("Audio")) {
                        books.add(new AudioBook(title, author, genre, type, cost, minutes));
                    } else if (type.equalsIgnoreCase("Printed")) {
                        books.add(new PrintedBook(title, author, genre,type, cost, pages));
                    } else {
                        System.out.println("Unknown book type, skipping: " + line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number, skipping: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }

        return books;
    }
    private static boolean isValidText(String text) { //checks if the string input is valid
        return !text.isEmpty() && !text.contains(",");
    }
}

