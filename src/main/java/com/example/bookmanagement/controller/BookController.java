package com.example.bookmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookmanagement.model.Book;
import com.example.bookmanagement.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;  

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }
    @DeleteMapping("/{id}") // Delete book by ID
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return bookService.updateBook(book);
}
@GetMapping("/search/{id}")
public Book searchBookById(@PathVariable Long id) {
    return bookService.getBookById(id); 

}
@GetMapping("/category/{category}")
public List<Book> searchBooksByCategory(@PathVariable String category) {
    return bookService.getBooksByCategory(category);
}
@GetMapping("/author/{author}")
public List<Book> searchBooksByAuthor(@PathVariable String author) {
    return bookService.getBooksByAuthor(author);
}
@GetMapping("/title/{title}")
public List<Book> searchBooksByTitle(@PathVariable String title) {
    return bookService.getBooksByAuthor(title);
}
@GetMapping("/sort/price")  
public List<Book> sortByPriceBooks(@PathVariable String query) {
    return bookService.sortByPriceBooks(query);
}
}