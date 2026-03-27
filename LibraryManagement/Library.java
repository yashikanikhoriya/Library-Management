import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Library {

    ArrayList<Book> books = FileHandler.loadBooks();
    Scanner sc = new Scanner(System.in);

    // ADD BOOK
    public void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book Added Successfully!");
        FileHandler.saveBooks(books);
    }

    // VIEW BOOKS
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        for (Book b : books) {
            System.out.println(b.id + " | " + b.title + " | " + b.author + " | Issued: " + b.isIssued);
        }
    }

    // ISSUE BOOK
    public void issueBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                b.issueDate = LocalDate.now();
                System.out.println("Book Issued on: " + b.issueDate);
                return;
            }
        }

        System.out.println("Book not available or already issued");
        FileHandler.saveBooks(books);
    }

    // RETURN BOOK WITH FINE
    public void returnBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id && b.isIssued) {

                LocalDate returnDate = LocalDate.now();
                long days = ChronoUnit.DAYS.between(b.issueDate, returnDate);

                int fine = 0;

                if (days > 7) {
                    fine = (int)(days - 7) * 5;
                }

                System.out.println("Returned after " + days + " days");

                if (fine > 0) {
                    System.out.println("Fine: ₹" + fine);
                } else {
                    System.out.println("No Fine");
                }

                b.isIssued = false;
                b.issueDate = null;

                return;
            }
        }

        System.out.println("Invalid Book ID or book not issued");
        FileHandler.saveBooks(books);
    }

    // 📊 REPORTS SYSTEM
    public void showReports() {

        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        System.out.println("\n===== REPORTS =====");

        System.out.println("\nAll Books:");
        for (Book b : books) {
            System.out.println(b.id + " | " + b.title + " | Issued: " + b.isIssued);
        }

        System.out.println("\nIssued Books:");
        for (Book b : books) {
            if (b.isIssued) {
                System.out.println(b.id + " | " + b.title);
            }
        }

        System.out.println("\nOverdue Books:");
        for (Book b : books) {
            if (b.isIssued) {
                long days = ChronoUnit.DAYS.between(b.issueDate, LocalDate.now());

                if (days > 7) {
                    System.out.println(b.id + " | " + b.title + " | " + days + " days");
                }
            }
        }
    }
}
