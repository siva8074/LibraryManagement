package Library.example.LibraryManagement.services;



import org.springframework.stereotype.Service;

import Library.example.LibraryManagement.entitys.Book;
import Library.example.LibraryManagement.entitys.Borrow;
import Library.example.LibraryManagement.entitys.Member;
import Library.example.LibraryManagement.interfaces.BorrowService;
import Library.example.LibraryManagement.repository.BookRepository;
import Library.example.LibraryManagement.repository.BorrowRepository;
import Library.example.LibraryManagement.repository.MemberRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowRepository borrowRepository;

    // ✅ Constructor Injection (No Lombok)
    public BorrowServiceImpl(BookRepository bookRepository,
                             MemberRepository memberRepository,
                             BorrowRepository borrowRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowRepository = borrowRepository;
    }

    // ✅ BORROW BOOK
    @Override
    public String borrowBook(Long memberId, Long bookId) {

        // 1. Validate Member
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        // 2. Validate Book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 3. Check availability
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available");
        }

        // 4. Check max 3 books rule
        List<Borrow> activeBorrows =
                borrowRepository.findByMemberAndReturnDateIsNull(member);

        if (activeBorrows.size() >= 3) {
            throw new RuntimeException("Member cannot borrow more than 3 books");
        }

        // 5. Check duplicate borrow
        borrowRepository.findByMemberAndBookAndReturnDateIsNull(member, book)
                .ifPresent(b -> {
                    throw new RuntimeException("Book already borrowed by this member");
                });

        // 6. Create Borrow Record
        Borrow borrow = new Borrow();
        borrow.setMember(member);
        borrow.setBook(book);
        borrow.setBorrowDate(LocalDate.now());
        borrow.setReturnDate(null);

        borrowRepository.save(borrow);

        // 7. Reduce available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        return "Book borrowed successfully";
    }

    // ✅ RETURN BOOK
    @Override
    public String returnBook(Long memberId, Long bookId) {

        // 1. Validate Member
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        // 2. Validate Book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 3. Find active borrow
        Borrow borrow = borrowRepository
                .findByMemberAndBookAndReturnDateIsNull(member, book)
                .orElseThrow(() -> new RuntimeException("No active borrow found"));

        // 4. Set return date
        borrow.setReturnDate(LocalDate.now());
        borrowRepository.save(borrow);

        // 5. Increase available copies
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return "Book returned successfully";
    }
}