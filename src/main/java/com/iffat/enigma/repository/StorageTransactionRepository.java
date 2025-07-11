package com.iffat.enigma.repository;

import com.iffat.enigma.entity.StorageTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StorageTransactionRepository extends JpaRepository<StorageTransaction, String> {
	List<StorageTransaction> findAllByStallIdIn(List<String> stallIds);
}
