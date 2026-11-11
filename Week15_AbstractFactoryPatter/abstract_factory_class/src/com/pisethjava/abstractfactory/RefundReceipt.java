package com.pisethjava.abstractfactory;

import java.math.BigDecimal;

public record RefundReceipt(
		String transactionId,
		PaymentProvider provider,
		BigDecimal amount
		) {

}
