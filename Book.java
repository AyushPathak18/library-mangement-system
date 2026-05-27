import java.time.LocalDate;

public class Book {
    private int bookId;
    private String bookName;
    private String authorName;
    private boolean isAvailable;
    private LocalDate issueDate;

    public Book(int bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isAvailable = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setIssueDate(LocalDate date) {
        this.issueDate = date;
    }

    public void displayDetails() {
        System.out.printf("[%d] %-30s  Author: %-20s  Status: %s%n",
                bookId, bookName, authorName,
                isAvailable ? "Available" : "Issued");
    }
}
