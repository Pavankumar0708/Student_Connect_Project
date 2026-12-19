
package com.studentconnect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.studentconnect.entity.Book;
import com.studentconnect.service.BookService;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    @Autowired
    private BookService bookService;

    // Add Book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.addBook(book), HttpStatus.CREATED);
    }

    // Get All Books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // Get Book By ID
    @GetMapping("/{bookId}")
    public ResponseEntity<Book> getBookById(@PathVariable Long bookId) {

        Book book = bookService.getBookById(bookId);

        if (book != null) {
            return ResponseEntity.ok(book);
        }

        return ResponseEntity.notFound().build();
    }

    // Update Book
    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long bookId,
            @RequestBody Book book) {

        Book updatedBook = bookService.updateBook(bookId, book);

        if (updatedBook != null) {
            return ResponseEntity.ok(updatedBook);
        }

        return ResponseEntity.notFound().build();
    }

    // Delete Book
    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable Long bookId) {

        String result = bookService.deleteBook(bookId);

        if (result.equals("Book deleted successfully!")) {
            return ResponseEntity.ok(result);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // Search By Book Name
    @GetMapping("/search/name/{bookName}")
    public ResponseEntity<List<Book>> searchByBookName(
            @PathVariable String bookName) {
        return ResponseEntity.ok(bookService.searchByBookName(bookName));
    }

    // Search By Author
    @GetMapping("/search/author/{author}")
    public ResponseEntity<List<Book>> searchByAuthor(
            @PathVariable String author) {
        return ResponseEntity.ok(bookService.searchByAuthor(author));
    }

    // Get Books By Subject
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<Book>> getBooksBySubject(
            @PathVariable String subject) {
        return ResponseEntity.ok(bookService.getBooksBySubject(subject));
    }

    // Get Books By Department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Book>> getBooksByDepartment(
            @PathVariable String department) {
        return ResponseEntity.ok(bookService.getBooksByDepartment(department));
    }

    // Get Books By Semester
    @GetMapping("/semester/{semester}")
    public ResponseEntity<List<Book>> getBooksBySemester(
            @PathVariable String semester) {
        return ResponseEntity.ok(bookService.getBooksBySemester(semester));
    }

    // Get Books By Condition
    @GetMapping("/condition/{condition}")
    public ResponseEntity<List<Book>> getBooksByCondition(
            @PathVariable String condition) {
        return ResponseEntity.ok(bookService.getBooksByCondition(condition));
    }

    // Get Books By Exchange Type
    @GetMapping("/exchange-type/{exchangeType}")
    public ResponseEntity<List<Book>> getBooksByExchangeType(
            @PathVariable String exchangeType) {
        return ResponseEntity.ok(bookService.getBooksByExchangeType(exchangeType));
    }

    // Get Books By Owner Email
    @GetMapping("/owner/{ownerEmail}")
    public ResponseEntity<List<Book>> getBooksByOwnerEmail(
            @PathVariable String ownerEmail) {
        return ResponseEntity.ok(bookService.getBooksByOwnerEmail(ownerEmail));
    }
}
