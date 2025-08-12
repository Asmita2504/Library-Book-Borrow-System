package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.model.BorrowModel;

public interface BorrowService {

	BorrowModel borrowBook(UUID bookId, UUID userId);

	BorrowModel returnBook(UUID bookId, UUID userId);

	List<BorrowModel> getBorrowedByUser(UUID userId);

}
