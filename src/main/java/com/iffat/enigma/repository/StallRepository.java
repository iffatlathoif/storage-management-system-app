package com.iffat.enigma.repository;

import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StallRepository extends JpaRepository<Stall, String> {
	List<Stall> findByMerchantId(String merchantId);
	List<Stall> findByMerchant(Merchant merchant);
	@Query("select s from Stall s join fetch s.merchant")
	Page<Stall> findAll(Pageable pageable);
}
