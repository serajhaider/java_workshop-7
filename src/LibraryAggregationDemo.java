import java.util.ArrayList;
import java.util.List;

public class LibraryAggregationDemo {

    // Book class
    static class Book {
        private String title;

        public Book(String title) {
            this.title = title;
        }

        public void showBook() {
            System.out.println("Book: " + title);
        }
    }

    // Library class
    static class Library {
        private List<Book> books;

        public Library(List<Book> books) {
            // Library holds references to existing Book objects
            this.books = books;
        }

        public void showLibraryBooks() {
            System.out.println("Library books:");
            for (Book book : books) {
                book.showBook();
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        // Create Book objects independently
        Book book1 = new Book("The Alchemist");
        Book book2 = new Book("1984");
        Book book3 = new Book("Harry Potter");

        List<Book> bookList = new ArrayList<>();
        bookList.add(book1);
        bookList.add(book2);
        bookList.add(book3);

        // Library holds the existing books
        Library library = new Library(bookList);
        library.showLibraryBooks();

        // Remove the Library
        library = null;
        System.out.println("\nLibrary removed, but books still exist:");

        // Books can still be accessed independently
        book1.showBook();
        book2.showBook();
        book3.showBook();
    }
}
