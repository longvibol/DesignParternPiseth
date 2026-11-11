package com.pisethjava.abstractfactory.api;

import com.pisethjava.abstractfactory.PaymentGateway;
import com.pisethjava.abstractfactory.PaymentProvider;

public interface PaymentProviderFactory {
	
	PaymentProvider provider();
	
	PaymentGateway createPaymentGateway();
	
	RefundGateway createRefundGateway();
	
	TransactionInquiry createTransactionInquiry();

}
