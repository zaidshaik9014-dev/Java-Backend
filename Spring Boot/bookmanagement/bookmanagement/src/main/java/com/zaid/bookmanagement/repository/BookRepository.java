package com.zaid.bookmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zaid.bookmanagement.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}