package com.librarysystem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private int capacity;

    public Library(int capacity) {
        this.capacity = capacity;
        this.books = new ArrayList<>();
    }

    public boolean addBook(Book book) {
        if (books.size() < capacity) {
            books.add(book);
            return true;
        }
        return false;
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("The library is empty.");
        } else {
            System.out.println("Library Books (" + getBookCount() + "/" + getCapacity() + "):");
            for (Book book : books) {
                System.out.println("- " + book);
            }
        }
    }

    public int getBookCount() {
        return books.size();
    }

    public int getCapacity() {
        return capacity;
    }
}
