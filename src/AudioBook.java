import java.util.ArrayList;
import java.util.List;

public class AudioBook extends Book{

        public int minutes;
        private static final double COST_PER_MINUTE = 0.25;

        public int getMinutes() {
            return minutes;
        }

        public AudioBook(String title, String author, String genre, String bookType, double cost, int minutes) {
            super(title, author, genre, cost, bookType);
            this.minutes = minutes;

        }
        @Override
        public double getCost(){
            return minutes * COST_PER_MINUTE;
        }

        public static double getAverageMinutes() {
            int totalMinutes = 0;
            int count = 0;

            for (Book book : Book.getAllBooks()) {
                if (book instanceof AudioBook) {
                    totalMinutes += ((AudioBook) book).getMinutes();
                    count++;
                }
            }

            if (count == 0) {
                return 0;
            }
            return (double) totalMinutes / count;
        }
        public static double getTotalAudioCost() {
            double total = 0;
            for (Book book : Book.getAllBooks()) {
                if (book instanceof AudioBook) {
                    total += book.getCost();
                }
            }
            return total;
        }
        @Override
        protected String toFileLine() {
            return title + "," + author + "," + genre + "," + this.getBookType() + ","+
                    "null" + "," +  this.getMinutes() + "," + cost;
        }

        @Override
        public String toString() {
            return super.toString() + ", Minutes: " + minutes;
        }
        public static void displayLastThree() {
            List<Book> audio = new ArrayList<>(); //creates a list of book objects that are audiobook types
            for (Book book : Book.getAllBooks()) {
                if (book instanceof AudioBook) {
                    audio.add(book);
                }
            }

            if (audio.isEmpty()) {
                System.out.println("No Audio books have been added."); //if there are audiobooks added
                return;
            }

            int start = Math.max(0, audio.size() - 3); //prevents loop from entering invalid indexes
            System.out.println("---- Last Three Printed Books ----"); //prints the info of the last 3 books
            for (int i = start; i < audio.size(); i++) {
                System.out.println(audio.get(i));
            }
        }

    }


