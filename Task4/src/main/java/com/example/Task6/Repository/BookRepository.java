package com.example.Task6.Repository;

import com.example.Task6.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book,Integer> {
    List<Book> findByAuthor(String author);
    List<Book> findByCategory(String category);
    List<Book> findByAvailableCopiesGreaterThan(int copies);
}