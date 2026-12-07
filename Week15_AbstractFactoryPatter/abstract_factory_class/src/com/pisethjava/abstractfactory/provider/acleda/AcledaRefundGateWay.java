package com.pisethjava.abstractfactory.provider.acleda;

import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.RefundReceipt;
import com.pisethjava.abstractfactory.api.RefundGateway;

public class AcledaRefundGateWay implements RefundGateway {

	@Override
	public RefundReceipt refund(PaymentReceipt originalPayment) {
		
		if (originalPayment.provider() != PaymentProvider.ACLEDA) {
			throw new IllegalArgumentException("Payment belongs to a different provier");
		}
	
		return new RefundReceipt(
				originalPayment.transactionId(),
				PaymentProvider.ACLEDA,
				originalPayment.amount()
				);
	}

}
