package com.example.Task6.Controller;

import com.example.Task6.Entity.Book;
import com.example.Task6.Service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service=service;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable int id) {
        Book book=service.getBookById(id);

        if(book==null) {
            return ResponseEntity.status(404).body("Book ID not found");
        }

        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable int id,@RequestBody Book book) {
        Book updated=service.updateBook(id,book);

        if(updated==null) {
            return ResponseEntity.status(404).body("Book ID not found");
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id) {
        if(!service.deleteBook(id)) {
            return ResponseEntity.status(404).body("Book ID not found");
        }

        return ResponseEntity.ok("Book deleted successfully");
    }

    @GetMapping("/author/{author}")
    public List<Book> getBooksByAuthor(@PathVariable String author) {
        return service.getBooksByAuthor(author);
    }

    @GetMapping("/category/{category}")
    public List<Book> getBooksByCategory(@PathVariable String category) {
        return service.getBooksByCategory(category);
    }

    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return service.getAvailableBooks();
    }

    @PatchMapping("/{id}/copies")
    public ResponseEntity<?> updateAvailableCopies(
            @PathVariable int id,@RequestBody Map<String,Integer> data) {

        Book updated=service.updateAvailableCopies(id,data.get("availableCopies"));

        if(updated==null) {
            return ResponseEntity.status(404).body("Book ID not found");
        }

        return ResponseEntity.ok(updated);
    }
}