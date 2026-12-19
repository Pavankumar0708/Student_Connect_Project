
package com.studentconnect.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentconnect.entity.Book;
import com.studentconnect.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long bookId) {
        return bookRepository.findById(bookId).orElse(null);
    }

    public Book updateBook(Long bookId, Book book) {

        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isPresent()) {

            Book existingBook = optionalBook.get();

            existingBook.setBookName(book.getBookName());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setSubject(book.getSubject());
            existingBook.setDepartment(book.getDepartment());
            existingBook.setSemester(book.getSemester());
            existingBook.setCondition(book.getCondition());
            existingBook.setExchangeType(book.getExchangeType());
            existingBook.setPrice(book.getPrice());
            existingBook.setOwnerName(book.getOwnerName());
            existingBook.setOwnerEmail(book.getOwnerEmail());
            existingBook.setContactNumber(book.getContactNumber());

            return bookRepository.save(existingBook);
        }

        return null;
    }

    public String deleteBook(Long bookId) {

        if (bookRepository.existsById(bookId)) {
            bookRepository.deleteById(bookId);
            return "Book deleted successfully!";
        }

        return "Book not found!";
    }

    public List<Book> searchByBookName(String bookName) {
        return bookRepository.findByBookNameContainingIgnoreCase(bookName);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> getBooksBySubject(String subject) {
        return bookRepository.findBySubjectIgnoreCase(subject);
    }

    public List<Book> getBooksByDepartment(String department) {
        return bookRepository.findByDepartmentIgnoreCase(department);
    }

    public List<Book> getBooksBySemester(String semester) {
        return bookRepository.findBySemester(semester);
    }

    public List<Book> getBooksByCondition(String condition) {
        return bookRepository.findByConditionIgnoreCase(condition);
    }

    public List<Book> getBooksByExchangeType(String exchangeType) {
        return bookRepository.findByExchangeTypeIgnoreCase(exchangeType);
    }

    public List<Book> getBooksByOwnerEmail(String ownerEmail) {
        return bookRepository.findByOwnerEmail(ownerEmail);
    }
}
