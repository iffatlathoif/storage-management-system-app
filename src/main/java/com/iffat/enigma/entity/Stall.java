package com.iffat.enigma.entity;

import com.iffat.enigma.enumeration.Size;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "stalls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stall {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(columnDefinition = "char(36)")
	private String id;
	private String name;
	@Enumerated(EnumType.STRING)
	private Size size;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@ManyToOne
	@JoinColumn(name = "merchant_id")
	private Merchant merchant;

	@Override
	public String toString() {
		return "Stall{" +
				"id='" + id + '\'' +
				", name='" + name + '\'' +
				", size=" + size +
				", createdAt=" + createdAt +
				", merchant=" + merchant +
				'}';
	}
}
