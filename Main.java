import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static Library library;

    public static void main(String[] args) {
        Librarian librarian = new Librarian(1, "Dr. Meena Sharma", "LIB-001");
        library = new Library("ABC College Library", librarian);

        library.addBook(new Book(101, "Introduction to Java", "Herbert Schildt"));
        library.addBook(new Book(102, "Data Structures & Algorithms", "Thomas H. Cormen"));
        library.addBook(new Book(103, "Operating System Concepts", "Silberschatz"));
        library.addBook(new Book(104, "Database Management Systems", "Ramakrishnan"));
        library.addBook(new Book(105, "Computer Networks", "Andrew Tanenbaum"));

        library.addStudent(new Student(201, "Arjun Mehta", "Computer Science"));
        library.addStudent(new Student(202, "Priya Singh", "Information Technology"));
        library.addStudent(new Student(203, "Rahul Gupta", "Electronics"));

        System.out.println("\nWelcome to " + library.getLibraryName());
        library.displayLibrarianInfo();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            System.out.println();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> library.displayAllBooks();
                case 3 -> addStudent();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> viewStudent();
                case 7 -> library.displayAllStudents();
                case 8 -> searchByAuthor();
                case 9 -> library.displayLibrarianInfo();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("        LIBRARY MANAGEMENT SYSTEM       ");
        System.out.println("========================================");
        System.out.println("  1. Add Book");
        System.out.println("  2. View All Books");
        System.out.println("  3. Add Student");
        System.out.println("  4. Issue Book");
        System.out.println("  5. Return Book");
        System.out.println("  6. View Student Details");
        System.out.println("  7. View All Students");
        System.out.println("  8. Search Book by Author");
        System.out.println("  9. View Librarian Info");
        System.out.println("  0. Exit");
        System.out.println("========================================");
    }

    private static void addBook() {
        try {
            int id = readInt("Book ID     : ");
            if (id <= 0) {
                throw new InvalidInputException("Book ID must be positive.");
            }

            String name = readString("Book Name   : ");
            String author = readString("Author Name : ");
            library.addBook(new Book(id, name, author));
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addStudent() {
        try {
            int id = readInt("Student ID  : ");
            if (id <= 0) {
                throw new InvalidInputException("Student ID must be positive.");
            }

            String name = readString("Name        : ");
            String dept = readString("Department  : ");
            library.addStudent(new Student(id, name, dept));
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void issueBook() {
        try {
            int sid = readInt("Student ID : ");
            int bid = readInt("Book ID    : ");
            library.issueBook(sid, bid);
        } catch (BookNotFoundException | BookAlreadyIssuedException |
                 BorrowLimitExceededException | StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        try {
            int sid = readInt("Student ID : ");
            int bid = readInt("Book ID    : ");
            library.returnBook(sid, bid);
        } catch (BookNotFoundException | BookNotBorrowedByStudentException |
                 StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStudent() {
        try {
            int sid = readInt("Student ID : ");
            library.displayStudent(sid);
        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchByAuthor() {
        String author = readString("Author name : ");
        library.searchByAuthor(author);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = sc.nextInt();
                sc.nextLine();
                return val;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
