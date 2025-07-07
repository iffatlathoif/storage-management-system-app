package com.iffat.enigma.repository;

import com.iffat.enigma.entity.StorageLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StorageLocationRepository extends JpaRepository<StorageLocation, String> {
}
