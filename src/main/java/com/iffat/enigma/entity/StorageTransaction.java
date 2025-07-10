package com.iffat.enigma.entity;

import com.iffat.enigma.enumeration.Status;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "storage_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageTransaction {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(columnDefinition = "char(36)")
	private String id;
	@Column(name = "start_date")
	private LocalDate startDate;
	@Column(name = "end_date")
	private LocalDate endDate;
	@Column(name = "monthly_price")
	private BigDecimal monthlyPrice;
	@Column(name = "total_price")
	private BigDecimal totalPrice;
	@Enumerated(EnumType.STRING)
	private Status status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@ManyToOne
	@JoinColumn(name = "stall_id")
	private Stall stall;
	@ManyToOne
	@JoinColumn(name = "storage_location_id")
	private StorageLocation storageLocation;
}
