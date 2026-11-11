package com.pisethjava.abstractfactory.provider.acleda;

import com.pisethjava.abstractfactory.PaymentGateway;
import com.pisethjava.abstractfactory.PaymentProvider;
import com.pisethjava.abstractfactory.api.PaymentProviderFactory;
import com.pisethjava.abstractfactory.api.RefundGateway;
import com.pisethjava.abstractfactory.api.TransactionInquiry;
import com.pisethjava.abstractfactory.provider.aba.AbaRefundGateWay;
import com.pisethjava.abstractfactory.provider.aba.AbaTransctionInquiry;

public class AcledaPaymentProviderFactory implements PaymentProviderFactory {

	@Override
	public PaymentProvider provider() {
	
		return PaymentProvider.ACLEDA;
	}

	@Override
	public PaymentGateway createPaymentGateway() {
		return new AcledaPaymentGateway();
	}

	@Override
	public RefundGateway createRefundGateway() {
		return new AcledaRefundGateWay();
	}

	@Override
	public TransactionInquiry createTransactionInquiry() {
		return new AcledaTransctionInquiry();
	}

}
