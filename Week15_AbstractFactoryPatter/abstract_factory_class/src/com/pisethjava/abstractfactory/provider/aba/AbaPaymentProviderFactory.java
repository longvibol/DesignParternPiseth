package com.pisethjava.abstractfactory.provider.aba;

import com.pisethjava.abstractfactory.PaymentGateway;
import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.api.PaymentProviderFactory;
import com.pisethjava.abstractfactory.api.RefundGateway;
import com.pisethjava.abstractfactory.api.TransactionInquiry;

public class AbaPaymentProviderFactory implements PaymentProviderFactory {

	@Override
	public PaymentProvider provider() {
	
		return PaymentProvider.ABA;
	}

	@Override
	public PaymentGateway createPaymentGateway() {
		return new AbaPaymentGateway();
	}

	@Override
	public RefundGateway createRefundGateway() {
		return new AbaRefundGateWay();
	}

	@Override
	public TransactionInquiry createTransactionInquiry() {
		return new AbaTransctionInquiry();
	}

}
