class BookNotFoundException extends Exception {
    public BookNotFoundException(int bookId) {
        super("Book with ID " + bookId + " not found.");
    }
}

class BookAlreadyIssuedException extends Exception {
    public BookAlreadyIssuedException(int bookId) {
        super("Book ID " + bookId + " is already issued.");
    }
}

class BorrowLimitExceededException extends Exception {
    public BorrowLimitExceededException() {
        super("Borrow limit reached. A student can hold at most 3 books.");
    }
}

class BookNotBorrowedByStudentException extends Exception {
    public BookNotBorrowedByStudentException(int bookId, int studentId) {
        super("Book ID " + bookId + " was not borrowed by Student ID " + studentId + ".");
    }
}

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(int studentId) {
        super("Student with ID " + studentId + " not found.");
    }
}

class InvalidInputException extends Exception {
    public InvalidInputException(String msg) {
        super("Invalid input: " + msg);
    }
}
