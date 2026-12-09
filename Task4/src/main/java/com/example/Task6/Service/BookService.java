package com.example.Task6.Service;

import com.example.Task6.DAO.BookDAO;
import com.example.Task6.Entity.Book;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookDAO dao;

    public BookService(BookDAO dao) {
        this.dao=dao;
    }

    public Book addBook(Book book) {
        return dao.save(book);
    }

    public List<Book> getAllBooks() {
        return dao.findAll();
    }

    public Book getBookById(int id) {
        return dao.findById(id).orElse(null);
    }

    public Book updateBook(int id,Book book) {
        Book existing=dao.findById(id).orElse(null);

        if(existing==null) {
            return null;
        }

        book.setBookId(id);
        return dao.save(book);
    }

    public boolean deleteBook(int id) {
        Book book=dao.findById(id).orElse(null);

        if(book==null) {
            return false;
        }

        dao.delete(book);
        return true;
    }

    public List<Book> getBooksByAuthor(String author) {
        return dao.findByAuthor(author);
    }

    public List<Book> getBooksByCategory(String category) {
        return dao.findByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return dao.findAvailableBooks();
    }

    public Book updateAvailableCopies(int id,int copies) {
        Book book=dao.findById(id).orElse(null);

        if(book==null) {
            return null;
        }

        book.setAvailableCopies(copies);
        return dao.save(book);
    }
}