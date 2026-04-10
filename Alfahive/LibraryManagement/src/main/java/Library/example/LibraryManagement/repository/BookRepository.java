package Library.example.LibraryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Library.example.LibraryManagement.entitys.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
