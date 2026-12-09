package com.example.Task6.DAO;

import com.example.Task6.Entity.Book;
import com.example.Task6.Repository.BookRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class BookDAO {
    private final BookRepository repository;

    public BookDAO(BookRepository repository) {
        this.repository=repository;
    }

    public Book save(Book book) {
        return repository.save(book);
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Optional<Book> findById(int id) {
        return repository.findById(id);
    }

    public void delete(Book book) {
        repository.delete(book);
    }

    public List<Book> findByAuthor(String author) {
        return repository.findByAuthor(author);
    }

    public List<Book> findByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Book> findAvailableBooks() {
        return repository.findByAvailableCopiesGreaterThan(0);
    }
}