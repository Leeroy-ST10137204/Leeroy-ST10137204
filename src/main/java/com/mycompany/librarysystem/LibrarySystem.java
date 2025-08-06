package com.mycompany.librarysystem;

import java.util.ArrayList;
import java.util.Optional;

// Custom exception
class BookNotFoundException extends Exception {
    public BookNotFoundException(String title) {
        super("Book with title \"" + title + "\" not found");
    }
}

// Book model
class Book {
    private String title;
    public Book(String title) { this.title = title; }
    public String getTitle() { return title; }
    @Override
    public String toString() { return title; }
}

// Base Library class
class Library {
    protected ArrayList<Book> books = new ArrayList<>();
    public void addBook(String title) {
        books.add(new Book(title));
    }
    public void removeBook(String title) throws BookNotFoundException {
        Optional<Book> found = books.stream()
            .filter(b -> b.getTitle().equals(title))
            .findFirst();
        if (found.isPresent()) {
            books.remove(found.get());
        } else {
            throw new BookNotFoundException(title);
        }
    }
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            System.out.println("Books currently in library:");
            books.forEach(b -> System.out.println("- " + b.getTitle()));
        }
    }
}

public class LibrarySystem extends Library {
    final int libraryCapacity = 100;

    @Override
    public void addBook(String title) {
        if (books.size() >= libraryCapacity) {
            System.out.println("Cannot add \"" + title + "\": library is full.");
            return;
        }
        super.addBook(title);
    }

    @Override
    public void removeBook(String title) throws BookNotFoundException {
        super.removeBook(title);
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Library System!");
        LibrarySystem library = new LibrarySystem();
        System.out.println(library.books.size() >= library.libraryCapacity
                ? "The library is full"
                : "The library can accept more books");

        library.addBook("Five Feet Apart");
        library.addBook("The A-Z laws of karma");
        library.addBook("It Ends With Us");

        try {
            library.removeBook("Black"); // not in library
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            library.removeBook("It Ends With Us");
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        library.displayBooks();
        System.out.println("Total books count: " + library.books.size());
    }
}
