package Prob3;

import java.util.HashMap;

public class Library {

    HashMap<String, Book> books = new HashMap<>();

    public void addBook(String ISBN, String title, String author){
        if(books.containsKey(ISBN)){
            System.out.println("Sorry, Book has already been added!");
        }else{
            books.put(ISBN, new Book(ISBN, title, author));
            System.out.println("Confirmed, Book has been added successfully!");
        }
    }

    public void borrowBook(String ISBN){
        if(books.containsKey(ISBN)){
            Book b = books.get(ISBN);
            if(!b.isBorrowed()){
                b.setBorrowed(true);
                System.out.println("Book borrowed successfully!");
            }else{
                System.out.println("Book has already been borrowed!");
            }
        }else{
            System.out.println("This book does not belong to this library!");
        }
    }

    public void returnBook(String ISBN){
        if(books.containsKey(ISBN)){
            Book b = books.get(ISBN);
            if(b.isBorrowed()) {
                b.setBorrowed(false);
                System.out.println("Thank you for returning the book!");
            }else {
                System.out.println("This book was not borrowed!");
            }
        }else{
            System.out.println("This book has not belong to this library!");
        }
    }

    public boolean isBookBorrowed(String ISBN){
        Book b = books.get(ISBN);
        return b != null && b.isBorrowed();
    }

    public Book getBookDetails(String ISBN){
        Book b = books.get(ISBN);
        return b != null ? b : null;
    }

    public void listAllBooks(){
        books.forEach((s, book1) -> {
            System.out.println(book1);
        });
    }

    public void listBorrowedBooks(){
        boolean found = false;

        for (Book b : books.values()){
            if(b.isBorrowed()) {
                System.out.println(b);
                found = true;
            }
        }

        if(!found){
            System.out.println("No book has been borrowed yet!");
        }

    }

}
