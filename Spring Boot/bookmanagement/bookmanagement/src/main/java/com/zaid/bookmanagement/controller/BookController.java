package com.zaid.bookmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zaid.bookmanagement.entity.Book;
import com.zaid.bookmanagement.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // create a book
    @PostMapping("/create")
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book createdBook = bookService.createBook(book);
        return ResponseEntity.status(201).body(createdBook);
    }

    // read one book
    @GetMapping("/get/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        Book bookResp = bookService.getBook(id);

        if (bookResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(bookResp);
    }

    // read all books
    @GetMapping("/getAll")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> bookList = bookService.getAllBooks();

        return ResponseEntity.ok(bookList);
    }

    // update a book
    @PutMapping("/update/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookReq) {
        Book bookResp = bookService.updateBook(id, bookReq);

        if (bookResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(bookResp);
    }

    // delete a book
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        boolean isDeleted = bookService.deleteBook(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().body("Record Deleted!");
    }
}