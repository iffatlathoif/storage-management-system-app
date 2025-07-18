package com.iffat.enigma.repository;

import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StorageTransactionRepository extends JpaRepository<StorageTransaction, String> {
	List<StorageTransaction> findAllByStallIdIn(List<String> stallIds);
	@Query("select count(st) from StorageTransaction st where ((current date between st.startDate and st.endDate) or st.startDate > current date ) " +
			"and st.status = ?1")
	Long findActiveStall(Status status);

	@Query("select count(st) from StorageTransaction st where st.storageLocation.id = ?1 and ((current date between st.startDate and st.endDate) or st.startDate > current date )")
	Long countLocationCapacityAvailable(String storageLocationId);
	@Query("select st from StorageTransaction st where st.stall.id = ?1 and ((current date between st.startDate and st.endDate) or st.startDate > current date )")
	Optional<StorageTransaction> findByStallIdAndActive(String stallId);
}
