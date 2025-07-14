package com.iffat.enigma.dto.request;

import com.iffat.enigma.enumeration.PaymentMethod;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {
	private PaymentMethod paymentMethod;
}
