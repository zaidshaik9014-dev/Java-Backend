package com.zaid.bookmanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.zaid.bookmanagement.entity.Book;
import com.zaid.bookmanagement.repository.BookRepository;

@Service
public class BookService {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(Book bookReq) {
        Book bookResp = bookRepository.save(bookReq);
        return bookResp;
    }

    public Book getBook(Long id) {
        Optional<Book> bookResp = bookRepository.findById(id);

        if (bookResp.isPresent()) {
            return bookResp.get();
        }

        return null;
    }

    public List<Book> getAllBooks() {
        List<Book> bookList = bookRepository.findAll();

        return bookList;
    }

    public Book updateBook(Long id, Book bookReq) {
        Optional<Book> existingBook = bookRepository.findById(id);

        if (existingBook.isEmpty()) {
            return null;
        }

        Book bookToSave = existingBook.get();

        bookToSave.setTitle(bookReq.getTitle());
        bookToSave.setAuthor(bookReq.getAuthor());
        bookToSave.setIsbn(bookReq.getIsbn());
        bookToSave.setPrice(bookReq.getPrice());
        bookToSave.setQuantity(bookReq.getQuantity());

        return bookRepository.save(bookToSave);
    }

    public boolean deleteBook(Long id) {
        boolean isBook = bookRepository.existsById(id);

        if (!isBook) {
            return false;
        }

        bookRepository.deleteById(id);

        return true;
    }
}