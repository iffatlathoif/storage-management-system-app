package com.iffat.enigma.repository;

import com.iffat.enigma.dto.MonthlyRevenueResponse;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, String> {
	Optional<Payment> findByStorageTransaction(StorageTransaction storageTransaction);
	@Query("SELECT " +
			"FUNCTION('DATE_FORMAT', p.paymentDate, '%Y-%m'), " +
			"SUM(p.amount) " +
			"FROM Payment p " +
			"WHERE p.status = 'PAID' AND FUNCTION('YEAR', p.paymentDate) = ?1 " +
			"GROUP BY FUNCTION('DATE_FORMAT', p.paymentDate, '%Y-%m')")
	List<Object[]> getMonthlyRevenue(String year);
}
