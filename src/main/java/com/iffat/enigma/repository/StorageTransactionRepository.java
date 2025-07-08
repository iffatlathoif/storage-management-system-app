package com.iffat.enigma.repository;

import com.iffat.enigma.entity.StorageTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StorageTransactionRepository extends JpaRepository<StorageTransaction, String> {
}
