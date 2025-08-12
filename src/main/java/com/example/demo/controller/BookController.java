package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BookModel;
import com.example.demo.service.BookService;

@RestController
public class BookController {

	@Autowired
	BookService bookService;
	
	@PostMapping("/books")
	public BookModel addBook(@RequestBody BookModel bookModel) {
        return bookService.addBook(bookModel);
    }
	
	 @GetMapping("/getAllBooks")
	    public List<BookModel> getAllBooks() {
	        return bookService.getAllBooks();
	    }
	 @PutMapping("/books/{bookId}")
	    public ResponseEntity<BookModel> updateBook(@PathVariable UUID bookId, @RequestBody BookModel updatedBook) {
	        return ResponseEntity.ok(bookService.updateBook(bookId, updatedBook));
	    }

	 @DeleteMapping("/books/bookId")
		public ResponseEntity<?> deleteBook(@PathVariable ("bookId") UUID bookId){
		return this.bookService.deleteBook(bookId);	
		}
	 
	 @GetMapping("/books/available")
	    public List<BookModel> getAvailableBooks() {
	        return bookService.getAvailableBooks();
	    }

}
