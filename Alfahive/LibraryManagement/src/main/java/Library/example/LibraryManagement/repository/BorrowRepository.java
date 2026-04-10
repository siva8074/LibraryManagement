package Library.example.LibraryManagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import Library.example.LibraryManagement.entitys.Book;
import Library.example.LibraryManagement.entitys.Borrow;
import Library.example.LibraryManagement.entitys.Member;

import java.util.List;
import java.util.Optional;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {

    // Get all active borrows of a member
    List<Borrow> findByMemberAndReturnDateIsNull(Member member);

    // Check if member already borrowed this book
    Optional<Borrow> findByMemberAndBookAndReturnDateIsNull(Member member, Book book);

    // Get all active borrows of a book (optional)
    List<Borrow> findByBookAndReturnDateIsNull(Book book);
}
