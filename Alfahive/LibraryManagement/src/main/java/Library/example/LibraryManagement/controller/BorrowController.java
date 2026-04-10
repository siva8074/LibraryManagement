package Library.example.LibraryManagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Library.example.LibraryManagement.interfaces.BorrowService;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService borrowService;

    // ✅ Constructor Injection (No Lombok)
    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    // ✅ Borrow Book
    @PostMapping
    public ResponseEntity<String> borrowBook(@RequestParam Long memberId,
                                             @RequestParam Long bookId) {
        return ResponseEntity.ok(borrowService.borrowBook(memberId, bookId));
    }

    // ✅ Return Book
    @PostMapping("/return")
    public ResponseEntity<String> returnBook(@RequestParam Long memberId,
                                             @RequestParam Long bookId) {
        return ResponseEntity.ok(borrowService.returnBook(memberId, bookId));
    }
}
