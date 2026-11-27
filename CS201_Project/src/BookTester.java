// Imports for different Java Libraries for compiling, user input, grouping and collecting, and file handling.
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;


public class BookTester{
    public static void main(String[] args){
        ArrayList<Book> bookLibrary = new ArrayList<>();
        String title, author, genre;
        int numPages;
        double audioDuration;

        Scanner scnr = new Scanner(System.in);
        boolean running = true;

        // Text-Based Interface
        int choice;

        // Command-Line Menu
        // Encapsulation includes restricting a variable to a class, controlling the access with getter methods, with enforced rules through conditionals.
        do {
            System.out.println("\n===== BOOK APPLICATION MENU =====");
            System.out.println("1. Add a Printed Book");
            System.out.println("2. Add an Audio Book");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Last 6 Books");
            System.out.println("5. Display Last 3 Printed Books");
            System.out.println("6. Display Last 3 Audio Books");
            System.out.println("7. Search Books");
            System.out.println("8. Display Statistics");
            System.out.println("9. Sort Books");
            System.out.println("10. Save Library");
            System.out.println("11. Load Library");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt(scnr);

            // Cases for Menu Options
            switch (choice) {
                case 1:
                    addPrintedBook(scnr, bookLibrary);
                    break;

                case 2:
                    addAudioBook(scnr, bookLibrary);
                    break;

                case 3:
                    displayAllBooks(bookLibrary);
                    break;

                case 4:
                    displayLastSixBooks(bookLibrary);
                    break;

                case 5:
                    PrintedBook.displayLastThreePrintedBooks();
                    break;

                case 6:
                    AudioBook.displayLastThreeAudioBooks();
                    break;

                case 7:
                    searchMenu(scnr, bookLibrary);
                    break;

                case 8:
                    displayStatistics(bookLibrary);
                    break;

                case 9:
                    sortMenu(scnr, bookLibrary);
                    break;

                case 10:
                    saveLibrary(bookLibrary);
                    break;

                case 11:
                    loadLibrary(bookLibrary);
                    break;

                case 12:
                    System.out.println("Exiting Book Application...");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-12.");
            }

        } while (choice != 12);

        // Stops the scanner from receiving user input.
        scnr.close();

    }

    // Reads Numeric User Inputs as Integers
    public static int readInt(Scanner scnr) {
        while (true) {
            try {
                return Integer.parseInt(scnr.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    // Function to Add a PrintedBook to the bookLibrary
    public static void addPrintedBook(Scanner scnr, ArrayList<Book> bookLibrary) {
        System.out.print("Enter book title: ");
        String title = scnr.nextLine();

        System.out.print("Enter author: ");
        String author = scnr.nextLine();

        System.out.print("Enter genre: ");
        String genre = scnr.nextLine();

        System.out.print("Enter number of pages: ");
        int pages = readInt(scnr);

        // Refuses to add PrintedBook if the number of pages are negative
        if (pages < 0) {
            System.out.println("Pages cannot be negative.");
            return;
        }

        PrintedBook book = new PrintedBook(title, author, genre, pages);

        bookLibrary.add(book);

        System.out.println("Printed book successfully added!");
    }

    // Function to add AudioBook to bookLibrary
    public static void addAudioBook(Scanner scnr, ArrayList<Book> bookLibrary) {

        System.out.print("Enter audiobook title: ");
        String title = scnr.nextLine();

        System.out.print("Enter author: ");
        String author = scnr.nextLine();

        System.out.print("Enter genre: ");
        String genre = scnr.nextLine();

        System.out.print("Enter duration in minutes: ");
        int duration = readInt(scnr);

        // Refuses to add AudioBook is duration is negative.
        if (duration < 0) {
            System.out.println("Duration cannot be negative.");
            return;
        }

        AudioBook book = new AudioBook(title, author, genre, duration);

        bookLibrary.add(book);

        System.out.println("Audiobook successfully added!");
    }

    // Function to control a search menu.
    public static void searchMenu(Scanner scnr, ArrayList<Book> bookLibrary) {
        int searchChoice;
        do {
            System.out.println("\n===== SEARCH MENU =====");
            System.out.println("1. Search by Title");
            System.out.println("2. Search by Author");
            System.out.println("3. Search by Genre");
            System.out.println("4. Search by Book Type");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter your choice: ");

            searchChoice = readInt(scnr);

            // Use of separate smaller functions for individual searching.
            switch (searchChoice) {
                case 1:
                    System.out.print("Enter title or part of title: ");
                    String title = scnr.nextLine();
                    searchByTitle(bookLibrary, title);
                    break;

                case 2:
                    System.out.print("Enter author name: ");
                    String author = scnr.nextLine();
                    searchByAuthor(bookLibrary, author);
                    break;

                case 3:
                    System.out.print("Enter genre: ");
                    String genre = scnr.nextLine();
                    searchByGenre(bookLibrary, genre);
                    break;

                case 4:
                    System.out.print("Enter book type (printed/audio): ");
                    String type = scnr.nextLine();
                    searchByBookType(bookLibrary, type);
                    break;

                case 5:
                    System.out.println("Returning to main menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }

        } while (searchChoice != 5);
    }

    // Function for controlling a sorting menu.
    public static void sortMenu(Scanner scnr, ArrayList<Book> bookLibrary) {
        int sortChoice;
        do {
            System.out.println("\n===== SORT BOOKS =====");
            System.out.println("1. Sort by Title");
            System.out.println("2. Sort by Author");
            System.out.println("3. Sort by Genre");
            System.out.println("4. Sort by Cost");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter your choice: ");

            sortChoice = readInt(scnr);

            // Separate smaller functions to control individual sorting.
            switch (sortChoice) {
                case 1:
                    sortBooksByTitle(bookLibrary);
                    break;
                case 2:
                    sortBooksByAuthor(bookLibrary);
                    break;
                case 3:
                    sortBooksByGenre(bookLibrary);
                    break;
                case 4:
                    sortBooksByCost(bookLibrary);
                    break;
                case 5:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        } while (sortChoice != 5);
    }

    // Function for displaying the last six books in the library.
    public static void displayLastSixBooks(ArrayList<Book> bookLibrary) {
        int start = Math.max(0, bookLibrary.size() - 6);

        for (int i = start; i < bookLibrary.size(); i++) {
            bookLibrary.get(i).displayDetails();
            System.out.println("--------------------");
        }
    }

    // Function for displaying all the books in the library.
    public static void displayAllBooks(ArrayList<Book> bookLibrary) {
        if (bookLibrary.isEmpty()) {
            System.out.println("The library is currently empty.");
            return;
        }
        System.out.println("\n===== ALL BOOKS =====");
        for (Book book : bookLibrary) {
            book.displayDetails();
            System.out.println("--------------------");
        }
    }

    // Function for displaying the stats of the whole library
    public static void displayStatistics(ArrayList<Book> bookLibrary) {

        System.out.println("\n===== LIBRARY STATISTICS =====");

        System.out.println("Total number of books: " + bookLibrary.size());

        System.out.println("Average printed book pages: "
                + PrintedBook.avgTotalPrintedBookPages());

        System.out.println("Average audiobook duration: "
                + AudioBook.avgTotalAudioBookDuration());

        if (bookLibrary.isEmpty()) {
            System.out.println("Total library cost: $0.00");
            System.out.println("No genres to display.");
            return;
        }

        // Calculate the total cost of all books
        double totalCost = bookLibrary.get(0).getTotalCost(bookLibrary);

        System.out.printf("Total library cost: $%.2f%n", totalCost);

        // Calculate the number of books per genre
        // Map Function used to implement two data types at once.
        Map<String, Integer> genreCounts =
                bookLibrary.get(0).numberBooksPerGenre(bookLibrary);

        System.out.println("\nBooks per genre:");

        for (String genre : genreCounts.keySet()) {
            System.out.println(genre + ": " + genreCounts.get(genre));
        }
    }
    // Function to save the user made library into a file "books.txt".
    public static void saveLibrary(ArrayList<Book> bookLibrary) {
        try (PrintWriter writer = new PrintWriter("books.txt")) {
            for (Book book : bookLibrary) {
                if (book instanceof PrintedBook) {
                    PrintedBook printed = (PrintedBook) book;

                    writer.println("PRINTED|"
                            + book.getTitle() + "|"
                            + book.getAuthor() + "|"
                            + book.getGenre() + "|"
                            + printed.getNumberOfPages());
                }
                else if (book instanceof AudioBook) {
                    AudioBook audio = (AudioBook) book;

                    writer.println("AUDIO|"
                            + book.getTitle() + "|"
                            + book.getAuthor() + "|"
                            + book.getGenre() + "|"
                            + audio.getDuration());
                }
            }
            System.out.println("Library successfully saved to books.txt");
        }
        catch (IOException e) {
            System.out.println("Error saving library: " + e.getMessage());
        }
    }

    // Function to load file "books.txt" into the running library.
    public static void loadLibrary(ArrayList<Book> bookLibrary) {
        try (Scanner fileScanner = new Scanner(new File("books.txt"))) {
            // Clear the existing library and subclass lists
            bookLibrary.clear();
            PrintedBook.clearPrintedBooks();
            AudioBook.clearAudioBooks();

            int loadedCount = 0;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] fields = line.split("\\|", -1);

                // Each record should contain 5 fields
                if (fields.length != 5) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }

                String type = fields[0];
                String title = fields[1];
                String author = fields[2];
                String genre = fields[3];

                try {
                    int value = Integer.parseInt(fields[4]);
                    // Negative values are invalid
                    if (value < 0) {
                        System.out.println("Skipping negative value: " + line);
                        continue;
                    }
                    if (type.equalsIgnoreCase("PRINTED")) {

                        PrintedBook book = new PrintedBook(
                                title, author, genre, value);
                        bookLibrary.add(book);
                        loadedCount++;
                    }

                    else if (type.equalsIgnoreCase("AUDIO")) {
                        AudioBook book = new AudioBook(
                                title, author, genre, value);
                        bookLibrary.add(book);
                        loadedCount++;
                    }

                    else {
                        System.out.println("Unknown book type: " + type);
                    }

                }
                catch (NumberFormatException e) {
                    System.out.println("Skipping invalid number: " + line);
                }
            }

            System.out.println("Successfully loaded " + loadedCount
                    + " books from books.txt");

        }
        catch (IOException e) {
            System.out.println("Error loading library: " + e.getMessage());
        }
    }

    // Functions to regulate searching by different book aspects
    public static void searchByTitle(ArrayList<Book> bookLibrary, String searchTitle) {
        boolean found = false;
        if (searchTitle.isEmpty()) {
            System.out.println("Search cannot be empty.");
            return;
        }
        for (Book book : bookLibrary) {
            if (book.getTitle().toLowerCase().contains(searchTitle.toLowerCase())) {
                book.displayDetails();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found matching title: " + searchTitle);
        }
    }

    public static void searchByAuthor(ArrayList<Book> bookLibrary, String searchAuthor) {
        boolean found = false;
        if (searchAuthor.isEmpty()) {
            System.out.println("Search cannot be empty.");
            return;
        }
        for (Book book : bookLibrary) {
            if (book.getAuthor().toLowerCase().contains(searchAuthor.toLowerCase())) {
                book.displayDetails();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found for author: " + searchAuthor);
        }
    }

    public static void searchByGenre(ArrayList<Book> bookLibrary, String searchGenre) {
        boolean found = false;
        if (searchGenre.isEmpty()) {
            System.out.println("Search cannot be empty.");
            return;
        }
        for (Book book : bookLibrary) {
            if (book.getGenre().toLowerCase().contains(searchGenre.toLowerCase())) {
                book.displayDetails();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found for genre: " + searchGenre);
        }
    }

    public static void searchByBookType(ArrayList<Book> bookLibrary, String searchType) {
        boolean found = false;
        if (!searchType.equalsIgnoreCase("printed")
                && !searchType.equalsIgnoreCase("audio")) {
            System.out.println("Please enter printed or audio.");
            return;
        }
        for (Book book : bookLibrary) {
            if (book.getBookType().equalsIgnoreCase(searchType)) {
                book.displayDetails();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found for book type: " + searchType);
        }
    }

    // Functions to regulate sorting by different book aspects
    public static void sortBooksByTitle(ArrayList<Book> bookLibrary) {
        ArrayList<Book> sortedLibrary = new ArrayList<>(bookLibrary);
        Collections.sort(sortedLibrary,
                Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
        System.out.println("\n===== BOOKS SORTED BY TITLE =====");
        displayAllBooks(sortedLibrary);
    }

    public static void sortBooksByAuthor(ArrayList<Book> bookLibrary) {
        ArrayList<Book> sortedLibrary = new ArrayList<>(bookLibrary);
        Collections.sort(sortedLibrary,
                Comparator.comparing(Book::getAuthor, String.CASE_INSENSITIVE_ORDER));
        System.out.println("\n===== BOOKS SORTED BY AUTHOR =====");
        displayAllBooks(sortedLibrary);
    }

    public static void sortBooksByGenre(ArrayList<Book> bookLibrary) {
        ArrayList<Book> sortedLibrary = new ArrayList<>(bookLibrary);
        Collections.sort(sortedLibrary,
                Comparator.comparing(Book::getGenre, String.CASE_INSENSITIVE_ORDER));
        System.out.println("\n===== BOOKS SORTED BY GENRE =====");
        displayAllBooks(sortedLibrary);
    }

    public static void sortBooksByCost(ArrayList<Book> bookLibrary) {
        ArrayList<Book> sortedLibrary = new ArrayList<>(bookLibrary);
        Collections.sort(sortedLibrary,
                Comparator.comparingDouble(Book::getCost));
        System.out.println("\n===== BOOKS SORTED BY COST =====");
        displayAllBooks(sortedLibrary);
    }
}