package org.example.mongodb.service;

import lombok.RequiredArgsConstructor;
import org.example.mongodb.model.Book;
import org.example.mongodb.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks(){
     return bookRepository.findAll();
    }

    public Book getBookById(String id){
        return bookRepository.findById(id).orElse(null);
    }
    public Book addBook(Book book){
       return bookRepository.save(book);
    }

    public Book updateBook(String id,Book book){
        book.setId(id);
        return bookRepository.save(book);
    }
    public void deleteBook(String id){
        bookRepository.deleteById(id);
    }



}
