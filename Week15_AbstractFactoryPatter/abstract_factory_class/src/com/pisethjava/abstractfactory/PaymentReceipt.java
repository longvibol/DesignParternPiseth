package com.pisethjava.abstractfactory;

import java.math.BigDecimal;

public record PaymentReceipt(
		String transactionId,
		PaymentProvider provider,
		BigDecimal amount) {

}
