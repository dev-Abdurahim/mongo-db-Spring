package org.example.mongodb.controller;

import org.example.mongodb.model.Book;
import org.example.mongodb.repository.BookRepository;
import org.example.mongodb.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;
    private final BookRepository bookRepository;

    public BookController(BookService bookService, BookRepository bookRepository) {
        this.service = bookService;
        this.bookRepository = bookRepository;
    }
    @GetMapping
    public List<Book> getAllBooks(){
        return service.getAllBooks();
    }
    @GetMapping("/{id}")
    public Book getBookById( @PathVariable String id){
        return service.getBookById(id);
    }

    @PostMapping
    public Book create(@RequestBody Book book){
        return service.addBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book book){
        return service.updateBook(id,book);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable String id){
        if(!bookRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        service.deleteBook(id);
        return ResponseEntity.noContent().build();
    }


}
