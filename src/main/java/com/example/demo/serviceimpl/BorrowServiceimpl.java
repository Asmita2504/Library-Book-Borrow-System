package com.example.demo.serviceimpl;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.BookModel;
import com.example.demo.model.BorrowModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.BorrowRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.BorrowService;

import jakarta.transaction.Transactional;

@Service
public class BorrowServiceimpl implements BorrowService{
	
	@Autowired
	BorrowRepository borrowRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	BookRepository bookRepository;

	@Transactional
	public BorrowModel borrowBook(UUID bookId, UUID userId) {
		BookModel book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        if (!book.isAvailable()) throw new RuntimeException("Book not available");

        UserModel user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        BorrowModel record = new BorrowModel();
        record.setBook(book);
        record.setUser(user);
        record.setBorrowDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusWeeks(2));
        record.setStatus("BORROWED");

        book.setAvailable(false);

        bookRepository.save(book);
        return borrowRepository.save(record);
	}

	@Override
	public BorrowModel returnBook(UUID bookId, UUID userId) {
		BorrowModel record = borrowRepository.findByBookBookIdAndUserUserIdAndStatus(bookId, userId, "BORROWED");
        if (record == null) throw new RuntimeException("No active borrow record found");

        record.setReturnDate(LocalDate.now());

        if (record.getDueDate().isBefore(LocalDate.now())) {
            record.setStatus("LATE");
        } else {
            record.setStatus("RETURNED");
        }

        BookModel book = record.getBook();
        book.setAvailable(true);

        bookRepository.save(book);
        return borrowRepository.save(record);
    }

	@Override
	public List<BorrowModel> getBorrowedByUser(UUID userId) {
	       return borrowRepository.findByUserUserId(userId);
	}
	}


