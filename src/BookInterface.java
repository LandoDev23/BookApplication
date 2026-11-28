
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public interface BookInterface {
    String FILE_NAME = "books.txt";

    default void displayAllBooks() {
        //buffered reader is faster to use than file reader, this reads from the Final variable "books.txt"
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) { //loop to go through file
                String[] parts = line.split(",");
                System.out.println(
                        "Title: " + parts[0] +
                                ", Author: " + parts[1] +
                                ", Genre: " + parts[2] +
                                ", Book type: " + parts[3] +
                                ", Pages: " + parts[4] +
                                ", Duration in Minutes: " + parts[5] +
                                ", Cost: $" +  parts[6]); //file format
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    String numberBooksPerGenre(); //two abstract methods that need to get implemented in inherited classes
    double getTotalCost();
}
