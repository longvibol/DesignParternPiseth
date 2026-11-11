package com.pisethjava.abstractfactory;

import java.math.BigDecimal;
import java.util.Objects;

public record PaymentRequest(String orderId, BigDecimal amount) {
	
	public PaymentRequest{
		Objects.requireNonNull(orderId, "orderId is required");
		Objects.requireNonNull(amount, "amount is required");
		
		if (orderId.isBlank()) {
			throw new IllegalArgumentException("orderId cannot be black");
		}
		
		if (amount.signum() <=0) {
			throw new IllegalArgumentException("amount must be positive");
		}
	}

}
