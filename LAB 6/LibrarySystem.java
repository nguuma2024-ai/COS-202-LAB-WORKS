//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.7
public class LibrarySystem {

    // Book class
    static class Book {
        String title;
        String author;
        String isbn;
        boolean isAvailable;

        public Book(String title, String author, String isbn) {
            this.title = title;
            this.author = author;
            this.isbn = isbn;
            this.isAvailable = true; // Available by default
        }
    }

    // Library class
    static class Library {
        Book[] books;

        public Library(Book[] books) {
            this.books = books;
        }

        public void borrow(String isbn) {
            for (Book book : books) {
                if (book != null && book.isbn.equals(isbn)) {
                    if (book.isAvailable) {
                        book.isAvailable = false;
                        System.out.println("Borrowed: " + book.title);
                    } else {
                        System.out.println("Sorry, '" + book.title + "' is already borrowed.");
                    }
                    return;
                }
            }
            System.out.println("Book with ISBN " + isbn + " not found.");
        }

        public void giveBack(String isbn) {
            for (Book book : books) {
                if (book != null && book.isbn.equals(isbn)) {
                    if (!book.isAvailable) {
                        book.isAvailable = true;
                        System.out.println("Returned: " + book.title);
                    } else {
                        System.out.println("'" + book.title + "' was not borrowed.");
                    }
                    return;
                }
            }
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    // Main method to test everything in one file
    public static void main(String[] args) {
        Book[] collection = {
            new Book("Things Fall Apart", "Chinua Achebe", "978-0385474542"),
            new Book("Half of a Yellow Sun", "Chimamanda Ngozi Adichie", "978-1400095209"),
            new Book("The Secret Lives of Baba Segi's Wives", "Lola Shoneyin", "978-0061946370")
        };

        Library myLibrary = new Library(collection);

        myLibrary.borrow("978-0385474542");   // Succeeds
        myLibrary.borrow("978-0385474542");   // Fails (already borrowed)
        myLibrary.giveBack("978-0385474542"); // Succeeds
        myLibrary.borrow("000-0000000000");   // Fails (not found)
    }
}