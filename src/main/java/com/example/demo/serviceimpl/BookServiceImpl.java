package com.example.demo.serviceimpl;

import java.util.List;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.model.BookModel;
import com.example.demo.repository.BookRepository;
import com.example.demo.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public BookModel addBook(BookModel bookModel) {
        return this.bookRepository.save(bookModel);
    }

    @Override
    public List<BookModel> getAllBooks() {
        return this.bookRepository.findAll();
    }

    @Override
    public BookModel updateBook(UUID bookId, BookModel updatedBook) {
        return bookRepository.findById(bookId).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setIsbn(updatedBook.getIsbn());
            book.setAvailable(updatedBook.isAvailable());
            return bookRepository.save(book);  
        }).orElseThrow(() -> new RuntimeException("Book not found"));
    }

	@Override
	public ResponseEntity<?> deleteBook(UUID bookId) {
		BookModel existingBook=this.bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException ("Book is not Found"));
		this.bookRepository.delete(existingBook);
		return new ResponseEntity<> ("Book Deleted Successfully", HttpStatus.OK);
	}

	@Override
	public List<BookModel> getAvailableBooks() {
		return bookRepository.findByAvailableTrue();

	}
	
}
