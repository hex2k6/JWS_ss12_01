package com.example.bookaop.service;

import com.example.bookaop.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Book createBook(Book book) {

        book.setId(idGenerator.getAndIncrement());

        books.add(book);

        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());

        return existingBook;
    }

    public boolean deleteBook(Long id) {

        return books.removeIf(book -> book.getId().equals(id));
    }
}
