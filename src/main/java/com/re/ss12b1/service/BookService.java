package com.re.ss12b1.service;

import com.re.ss12b1.entity.Book;
import com.re.ss12b1.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sách có id = " + id));
    }

    public Book createBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    public Book updateBook(Long id, Book bookUpdate) {
        Book book = getBookById(id);

        book.setTitle(bookUpdate.getTitle());
        book.setAuthor(bookUpdate.getAuthor());
        book.setPrice(bookUpdate.getPrice());

        return book;
    }

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }
}
