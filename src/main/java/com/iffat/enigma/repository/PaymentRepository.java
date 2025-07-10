package com.iffat.enigma.repository;

import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, String> {
	Optional<Payment> findByStorageTransaction(StorageTransaction storageTransaction);
}
