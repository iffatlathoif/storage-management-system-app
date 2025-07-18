package com.iffat.enigma.repository;

import com.iffat.enigma.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, String> {
	Optional<Admin> findByUsername(String username);
}
