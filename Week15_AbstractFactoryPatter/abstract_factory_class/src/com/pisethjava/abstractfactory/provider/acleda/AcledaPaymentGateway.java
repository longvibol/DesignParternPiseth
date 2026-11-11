package com.pisethjava.abstractfactory.provider.acleda;

import com.pisethjava.abstractfactory.PaymentGateway;
import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.PaymentRequest;

public class AcledaPaymentGateway implements PaymentGateway {

	@Override
	public PaymentReceipt pay(PaymentRequest request) {
		
		return new PaymentReceipt(
				"Acleda-" + request.orderId(),
				PaymentProvider.ACLEDA,
				request.amount()
				);
	}

}
