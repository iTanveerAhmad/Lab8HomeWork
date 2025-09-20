package Prob3;

import java.util.HashMap;

public class LibraryTest {


    public static void main(String[] args) {
        Library library = new Library();

        // 1. Add books
        library.addBook("978-0134685991", "Effective Java", "Joshua Bloch");
        library.addBook("978-0596009205", "Head First Java", "Kathy Sierra");
        library.addBook("978-0321356680", "Java Concurrency in Practice", "Brian Goetz");


        // 2. Try adding a duplicate ISBN
        library.addBook("978-0134685991", "Effective Java", "Joshua Bloch");

        System.out.println("\n--- List all books ---");
        library.listAllBooks();

        // 3. Borrow books
        library.borrowBook("978-0134685991"); // borrow Effective Java
        library.borrowBook("978-0321356680"); // borrow Java Concurrency
        library.borrowBook("978-0134685991"); // try borrowing again (already borrowed)
        library.borrowBook("978-0000000000"); // invalid ISBN

        System.out.println("\n--- List borrowed books ---");
        library.listBorrowedBooks();

        // 4. Check if books are borrowed
        System.out.println("\nIs 'Effective Java' borrowed? " +
                library.isBookBorrowed("978-0134685991"));
        System.out.println("Is 'Head First Java' borrowed? " +
                library.isBookBorrowed("978-0596009205"));

        // 5. Return books
        library.returnBook("978-0134685991"); // return Effective Java
        library.returnBook("978-0134685991"); // try returning again (already returned)
        library.returnBook("978-0000000000"); // invalid ISBN

        System.out.println("\n--- List borrowed books after returning ---");
        library.listBorrowedBooks();

        // 6. Get book details
        System.out.println("\nDetails of 'Head First Java':");
        System.out.println(library.getBookDetails("978-0596009205"));

        System.out.println("\nDetails of non-existent book:");
        System.out.println(library.getBookDetails("978-0000000000"));

    }

}
