package org.example.slavik.book.service;

import org.example.slavik.book.model.Book;
import org.example.slavik.book.model.BookStatus;
import org.example.slavik.book.model.dto.BookUpdateDto;

import java.util.List;

public interface BookService {
    Book addBook(String bookName, String authorName, BookStatus bookStatus, int date);

    boolean deleteById(int id);

    boolean update(int id, BookUpdateDto bookUpdateDto);

    List<Book> searchByBookName(String name);

    List<Book> findAll();

    String printBooks(Book book);
}
