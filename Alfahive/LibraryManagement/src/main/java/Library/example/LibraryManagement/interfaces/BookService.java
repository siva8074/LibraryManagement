package Library.example.LibraryManagement.interfaces;



import java.util.List;

import Library.example.LibraryManagement.entitys.Book;

public interface BookService {

    Book addBook(Book book);

    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book updateBook(Long id, Book book);

    void deleteBook(Long id);
}
