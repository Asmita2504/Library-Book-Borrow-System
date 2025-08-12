package com.example.demo.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.BorrowModel;
import com.example.demo.service.BorrowService;

@Repository
public interface BorrowRepository extends JpaRepository<BorrowModel, UUID> {

	BorrowModel findByBookBookIdAndUserUserIdAndStatus(UUID bookId, UUID userId, String string);

	List<BorrowModel> findByUserUserId(UUID userId);

}
