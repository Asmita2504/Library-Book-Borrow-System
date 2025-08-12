package com.example.demo.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.BorrowModel;
import com.example.demo.service.BorrowService;

@RestController
public class BorrowController {
	
	@Autowired
	BorrowService borrowService;
	
	 @PostMapping("/borrow/{bookId}/user/{userId}")
	    public ResponseEntity<BorrowModel> borrowBook(@PathVariable UUID bookId, @PathVariable UUID userId) {
	        return ResponseEntity.ok(borrowService.borrowBook(bookId, userId));
	    }
	 
	 @PostMapping("/return/{bookId}/user/{userId}")
	    public ResponseEntity<BorrowModel> returnBook(@PathVariable UUID bookId, @PathVariable UUID userId) {
	        return ResponseEntity.ok(borrowService.returnBook(bookId, userId));
	    }
	 
	 @GetMapping("/borrowed/user/{userId}")
	    public List<BorrowModel> getBorrowedBooks(@PathVariable UUID userId) {
	        return borrowService.getBorrowedByUser(userId);
	    }

}
