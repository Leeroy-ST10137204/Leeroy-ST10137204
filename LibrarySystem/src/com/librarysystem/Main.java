package com.librarysystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Library System!");
        Library library = new Library(5); // Set library capacity to 5
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Add some initial books for demonstration
        library.addBook(new Book("The Hobbit", "J.R.R. Tolkien", "978-0-345-33968-3"));
        library.addBook(new Book("The Fellowship of the Ring", "J.R.R. Tolkien", "978-0-345-33970-6"));

        while (running) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. Add a new book");
            System.out.println("2. Display all books");
            System.out.println("3. Exit");
            System.out.print("> ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }


            switch (choice) {
                case 1:
                    if (library.getBookCount() >= library.getCapacity()) {
                        System.out.println("The library is full. Cannot add more books.");
                    } else {
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        if (!library.addBook(new Book(title, author, isbn))) {
                            // This case should not be reached due to the check above, but it's good practice
                            System.out.println("Failed to add book. The library might be full.");
                        } else {
                            System.out.println("Book added successfully.");
                        }
                    }
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Thank you for using the Library System!");
        scanner.close();
    }
}
