public interface LibraryOperations {
    void issueBook(int studentId, int bookId)
        throws BookNotFoundException, BookAlreadyIssuedException,
               BorrowLimitExceededException, StudentNotFoundException;

    void returnBook(int studentId, int bookId)
        throws BookNotFoundException, BookNotBorrowedByStudentException,
               StudentNotFoundException;
}
