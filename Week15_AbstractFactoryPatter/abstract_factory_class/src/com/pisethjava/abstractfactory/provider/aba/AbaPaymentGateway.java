package com.pisethjava.abstractfactory.provider.aba;

import com.pisethjava.abstractfactory.PaymentGateway;
import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.PaymentRequest;
import com.pisethjava.abstractfactory.api.PaymentGateWay;

public class AbaPaymentGateway implements PaymentGateway {

	@Override
	public PaymentReceipt pay(PaymentRequest request) {
		
		return new PaymentReceipt(
				"ABA-" + request.orderId(),
				PaymentProvider.ABA,
				request.amount()
				);
	}

}
