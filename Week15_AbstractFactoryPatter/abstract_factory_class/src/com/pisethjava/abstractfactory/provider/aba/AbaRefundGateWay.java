package com.pisethjava.abstractfactory.provider.aba;

import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.RefundReceipt;
import com.pisethjava.abstractfactory.api.RefundGateway;

public class AbaRefundGateWay implements RefundGateway {

	@Override
	public RefundReceipt refund(PaymentReceipt originalPayment) {
		
		if (originalPayment.provider() != PaymentProvider.ABA) {
			throw new IllegalArgumentException("Payment belongs to a different provier");
		}
	
		return new RefundReceipt(
				originalPayment.transactionId(),
				PaymentProvider.ABA,
				originalPayment.amount()
				);
	}

}
