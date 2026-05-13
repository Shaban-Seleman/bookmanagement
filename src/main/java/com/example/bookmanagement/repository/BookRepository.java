package com.example.bookmanagement.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.RowMapper;
import com.example.bookmanagement.model.Book;

@Repository
public class BookRepository {
  

    private final JdbcTemplate jdbcTemplate;
    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    RowMapper<Book> bookRowMapper = (rs, rowNum) -> {
        Book book = new Book();
        book.setId(rs.getLong("id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setCategory(rs.getString("category"));
        book.setQuantity(rs.getInt("quantity"));
        book.setPrice(rs.getDouble("price"));
        return book;
    };
public List<Book> findAll() {
    String sql = "SELECT * FROM books";
    return jdbcTemplate.query(sql, bookRowMapper);
   


}
public Book saveBook(Book book) {
   String sql = """
        INSERT INTO books (title, author, category, quantity, price) 
        VALUES (?, ?, ?, ?, ?)
    """;
    jdbcTemplate.update(sql, 
        book.getTitle(), 
        book.getAuthor(), 
        book.getCategory(), 
        book.getQuantity(), 
        book.getPrice());

    return book;    
}
public Book findById(Long id) {
    String sql = "SELECT * FROM books WHERE id = ?";
    if (id == null) {
        return null;
    }
    if (id < 0) {
        return null;
    }

    return jdbcTemplate.queryForObject(sql, bookRowMapper, id); 
}
public Book deleteBookById(Long id) {
    String sql = "DELETE FROM books WHERE id = ?";
    if (id == null) {
        return null;
    }
    if (id < 0) {
        return null;
    }
    Book bookToDelete = findById(id);
    jdbcTemplate.update(sql, id);
    return bookToDelete;    
}

public Book updateBook(Book book) {
    String sql = """
        UPDATE books 
        SET title = ?, author = ?, category = ?, quantity = ?, price = ? 
        WHERE id = ?
    """;
    jdbcTemplate.update(sql, 
        book.getTitle(), 
        book.getAuthor(), 
        book.getCategory(), 
        book.getQuantity(), 
        book.getPrice(),
        book.getId());
    return book;    
}
public List<Book> findByAuthorOrTitle(String author, String title) {
    String sql = "SELECT * FROM books WHERE author = ? OR title = ?";
    return jdbcTemplate.query(sql, bookRowMapper, author, title);
}

public List<Book> getBooksByCategory(String category) {
    String sql = "SELECT * FROM books WHERE category = ?";
    return jdbcTemplate.query(sql, bookRowMapper, category);
}
public List<Book> getLowStockBooks() {
    String sql = "SELECT * FROM books WHERE quantity < 5";
    return jdbcTemplate.query(sql, bookRowMapper);
}
//pagination method stub


public List<Book> getBooksByPage(int page, int size) {
    String sql = "SELECT * FROM books LIMIT ? OFFSET ?";
    int offset = (page - 1) * size;
    return jdbcTemplate.query(sql, bookRowMapper, size, offset);
}
public List<Book> sortByPriceBooks(String author) {
    String sql = "SELECT * FROM books WHERE author = ? ORDER BY price ASC   ";
    return jdbcTemplate.query(sql, bookRowMapper, author);
}
}