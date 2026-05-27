import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Library implements LibraryOperations {

    private static final double FINE_PER_DAY = 2.0;
    private static final int MAX_LOAN_DAYS = 14;

    private String libraryName;
    private List<Book> books;
    private List<Student> students;
    private Librarian librarian;

    public Library(String libraryName, Librarian librarian) {
        this.libraryName = libraryName;
        this.librarian = librarian;
        this.books = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: [" + book.getBookId() + "] " + book.getBookName());
    }

    public void displayAllBooks() {
        System.out.println("\nAll Books in " + libraryName);
        System.out.println("----------------------------------------");

        if (books.isEmpty()) {
            System.out.println("No books found.");
        } else {
            books.forEach(Book::displayDetails);
        }

        System.out.println("----------------------------------------\n");
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student registered: [" + student.getId() + "] " + student.getName());
    }

    public Book findBook(int bookId) throws BookNotFoundException {
        return books.stream()
                .filter(b -> b.getBookId() == bookId)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    public Student findStudent(int studentId) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(studentId));
    }

    public void searchByAuthor(String author) {
        System.out.println("\nSearch results for author: \"" + author + "\"");

        boolean found = false;
        for (Book b : books) {
            if (b.getAuthorName().equalsIgnoreCase(author)) {
                b.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found by this author.");
        }
    }

    @Override
    public void issueBook(int studentId, int bookId)
            throws BookNotFoundException, BookAlreadyIssuedException,
                   BorrowLimitExceededException, StudentNotFoundException {

        Book book = findBook(bookId);
        Student student = findStudent(studentId);

        if (!book.isAvailable()) {
            throw new BookAlreadyIssuedException(bookId);
        }

        student.borrowBook(book);
        book.setAvailable(false);
        book.setIssueDate(LocalDate.now());

        System.out.printf("Book [%d] \"%s\" issued to %s (ID %d). Due: %s%n",
                bookId, book.getBookName(), student.getName(), studentId,
                LocalDate.now().plusDays(MAX_LOAN_DAYS));
    }

    @Override
    public void returnBook(int studentId, int bookId)
            throws BookNotFoundException, BookNotBorrowedByStudentException,
                   StudentNotFoundException {

        Book book = findBook(bookId);
        Student student = findStudent(studentId);

        student.returnBook(book);
        book.setAvailable(true);

        double fine = 0;
        if (book.getIssueDate() != null) {
            long daysHeld = ChronoUnit.DAYS.between(book.getIssueDate(), LocalDate.now());
            if (daysHeld > MAX_LOAN_DAYS) {
                fine = (daysHeld - MAX_LOAN_DAYS) * FINE_PER_DAY;
            }
        }
        book.setIssueDate(null);

        System.out.printf("Book [%d] \"%s\" returned by %s.%n",
                bookId, book.getBookName(), student.getName());

        if (fine > 0) {
            System.out.printf("Late fine: Rs. %.2f%n", fine);
        }
    }

    public void displayStudent(int studentId) throws StudentNotFoundException {
        findStudent(studentId).displayDetails();
    }

    public void displayAllStudents() {
        System.out.println("\nRegistered Students");
        System.out.println("----------------------------------------");

        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(Student::displayDetails);
        }

        System.out.println("----------------------------------------\n");
    }

    public void displayLibrarianInfo() {
        librarian.displayDetails();
    }

    public String getLibraryName() {
        return libraryName;
    }
}
