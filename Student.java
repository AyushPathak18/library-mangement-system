import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private static final int BORROW_LIMIT = 3;

    private String department;
    private List<Book> borrowedBooks;

    public Student(int id, String name, String department) {
        super(id, name);
        this.department = department;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) throws BorrowLimitExceededException {
        if (borrowedBooks.size() >= BORROW_LIMIT) {
            throw new BorrowLimitExceededException();
        }
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) throws BookNotBorrowedByStudentException {
        if (!borrowedBooks.remove(book)) {
            throw new BookNotBorrowedByStudentException(book.getBookId(), getId());
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Student Details");
        System.out.println("----------------------------------------");
        System.out.printf("ID         : %d%n", getId());
        System.out.printf("Name       : %s%n", getName());
        System.out.printf("Department : %s%n", department);
        System.out.printf("Books held : %d / %d%n", borrowedBooks.size(), BORROW_LIMIT);

        if (!borrowedBooks.isEmpty()) {
            System.out.println("Borrowed   :");
            for (Book b : borrowedBooks) {
                System.out.printf("  -> [%d] %s%n", b.getBookId(), b.getBookName());
            }
        }

        System.out.println("----------------------------------------");
    }
}
