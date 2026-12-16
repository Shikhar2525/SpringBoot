package com.spring.springdemo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.spring.springdemo.entities.Book;
import com.spring.springdemo.services.BookService;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;
    
    @GetMapping("/getAllBooks")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/getBookById/{id}")
    public Book getBookById(@PathVariable int id){
        return bookService.getBookById(id);
    }

}
