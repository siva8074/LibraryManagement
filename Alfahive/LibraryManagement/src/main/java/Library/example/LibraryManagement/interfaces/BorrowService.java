package Library.example.LibraryManagement.interfaces;



public interface BorrowService {

    String borrowBook(Long memberId, Long bookId);

    String returnBook(Long memberId, Long bookId);
}