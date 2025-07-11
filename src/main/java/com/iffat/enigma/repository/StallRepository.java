package com.iffat.enigma.repository;

import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StallRepository extends JpaRepository<Stall, String> {
	List<Stall> findByMerchantId(String merchantId);
	List<Stall> findByMerchant(Merchant merchant);
}
