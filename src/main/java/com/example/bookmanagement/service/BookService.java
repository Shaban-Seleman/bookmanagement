package com.example.bookmanagement.service;

import java.util.List;

import org.apache.tomcat.util.digester.Rules;
import org.springframework.core.annotation.MergedAnnotations.Search;
import org.springframework.stereotype.Service;

import com.example.bookmanagement.exception.BookNotFoundException;
import com.example.bookmanagement.exception.InvalidBookException;
import com.example.bookmanagement.model.Book;
import com.example.bookmanagement.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;    

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    public Book addBook(Book book) {
        validateBookData(book);
        return bookRepository.saveBook(book);
    }

    private void validateBookData(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty() || book.getTitle().length() < 3) {
            throw new InvalidBookException("Book title cannot be null or empty");
        }
        if (book.getAuthor() == null || book.getAuthor().isEmpty() || book.getAuthor().length() < 3) {
            throw new InvalidBookException("Book author cannot be null or empty");
        }
        if (book.getCategory() == null || book.getCategory().isEmpty()) {
            throw new InvalidBookException("Book category cannot be null or empty");
        }
        if (book.getQuantity() < 0) {
            throw new InvalidBookException("Book quantity cannot be negative");
        }
        if (book.getPrice() < 0) {
            throw new InvalidBookException("Book price cannot be negative");
        }
    }

    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + id + " not found");
        }
        bookRepository.deleteBookById(id);
    }
    public Book getBookById(Long id) {
        Book book = bookRepository.findById(id);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + id + " not found");
        }
        return book;
    }
    public Book updateBook(Book book) {
        validateBookData(book);
        Book existingBook = bookRepository.findById(book.getId());
        if (existingBook == null) {
            throw new BookNotFoundException("Book with ID " + book.getId() + " not found");
        }
        return bookRepository.updateBook(book);
    }

//     Search books by category
// Search books by author
// Pagination
// Sorting by price
// Low-stock alert endpoint
// Logging
   public List<Book> searchBooks(String query) {
    List<Book> books = bookRepository.findByAuthorOrTitle(query, query);
    if (books.isEmpty()) {
        throw new BookNotFoundException("No books found for query: " + query);
    }
        return books;
        
    }

    public List<Book> getLowStockBooks() {
        List<Book> books = bookRepository.getLowStockBooks();
        if (books.isEmpty()) {
            throw new BookNotFoundException("No low stock books found");
        }
        return bookRepository.getLowStockBooks();
    }
    

    public List<Book> getBooksByCategory(String category) {
        List<Book> books = bookRepository.getBooksByCategory(category); 
        boolean categoryExists = books.stream()
            .anyMatch(book -> book.getCategory().equalsIgnoreCase(category));
        if (!categoryExists) {
            throw new BookNotFoundException("No books found for category: " + category);
        }
        return bookRepository.getBooksByCategory(category);
    }
    public List<Book> getBooksByAuthor(String author) {
        List<Book> books = bookRepository.findByAuthorOrTitle(author, author); 
        boolean authorExists = books.stream()
            .anyMatch(book -> book.getAuthor().equalsIgnoreCase(author));
        if (!authorExists) {
            throw new BookNotFoundException("No books found for author: " + author);
        }
        return bookRepository.findByAuthorOrTitle(author, author);  
    }
    public List<Book> sortByPriceBooks(String query) {
        List<Book> books = bookRepository.sortByPriceBooks(query); 
        boolean authorExists = books.stream()
            .anyMatch(book -> book.getAuthor().equalsIgnoreCase(query));
        if (!authorExists) {
            throw new BookNotFoundException("No books found for author: " + query);
        }
        return bookRepository.sortByPriceBooks(query);
    }
}
