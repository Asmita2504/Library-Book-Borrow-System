package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.example.demo.model.BookModel;

public interface BookService {

	BookModel addBook(BookModel bookModel);

	List<BookModel> getAllBooks();

	BookModel updateBook(UUID bookId, BookModel updatedBook);

	ResponseEntity<?> deleteBook(UUID bookId);

	List<BookModel> getAvailableBooks();



}
