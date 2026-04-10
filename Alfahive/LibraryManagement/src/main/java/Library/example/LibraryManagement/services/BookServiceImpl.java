package Library.example.LibraryManagement.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import Library.example.LibraryManagement.entitys.Book;
import Library.example.LibraryManagement.interfaces.BookService;
import Library.example.LibraryManagement.repository.BookRepository;

import java.util.List;

@Service
@RequiredArgsConstructor

public class BookServiceImpl implements BookService {
	
	private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ✅ Add Book
    @Override
    public Book addBook(Book book) {
        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new RuntimeException("Available copies cannot exceed total copies");
        }
        return bookRepository.save(book);
    }

    // ✅ Get All Books
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // ✅ Get Book by ID
    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    // ✅ Update Book
    @Override
    public Book updateBook(Long id, Book book) {
        Book existingBook = getBookById(id);

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setGenre(book.getGenre());
        existingBook.setPublishedYear(book.getPublishedYear());
        existingBook.setAvailableCopies(book.getAvailableCopies());
        existingBook.setTotalCopies(book.getTotalCopies());

        if (existingBook.getAvailableCopies() > existingBook.getTotalCopies()) {
            throw new RuntimeException("Available copies cannot exceed total copies");
        }

        return bookRepository.save(existingBook);
    }

    // ✅ Delete Book
    @Override
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }
}
