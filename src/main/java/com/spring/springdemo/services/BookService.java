package com.spring.springdemo.services;

import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Component;

import com.spring.springdemo.entities.Book;

@Component
public class BookService {
    private static List<Book> books = new ArrayList<>();

    static{
        books.add(new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 10.99));
        books.add(new Book(2, "To Kill a Mockingbird", "Harper Lee", 12.99));
        books.add(new Book(3, "1984", "George Orwell", 9.99));
        books.add(new Book(4, "Pride and Prejudice", "Jane Austen", 8.99));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id){
        for(Book b: books){
            if(b.getId() == id){
                return b;
            }
        }
        throw new RuntimeException( "No book found on id: "+id);
    }
}
