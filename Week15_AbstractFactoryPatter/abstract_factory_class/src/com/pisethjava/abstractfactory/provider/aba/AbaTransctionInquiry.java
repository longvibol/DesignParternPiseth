package com.pisethjava.abstractfactory.provider.aba;

import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.TransactionStatus;
import com.pisethjava.abstractfactory.api.TransactionInquiry;

public class AbaTransctionInquiry implements TransactionInquiry {

	@Override
	public TransactionStatus check(PaymentReceipt originalPayment) {
		if (originalPayment.provider() != PaymentProvider.ABA) {
			throw new IllegalArgumentException("Payment belongs to a different provider");
		}
		return TransactionStatus.PAID;
	}

}
