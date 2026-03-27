import java.time.*;

public class Book {
    int id;
    String title;
    String author;
    boolean isIssued;
    LocalDate issueDate;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issueDate = null;
    }
}
