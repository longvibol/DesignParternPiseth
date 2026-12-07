package com.pisethjava.abstractfactory;

import java.util.Objects;

import com.pisethjava.abstractfactory.api.PaymentProviderFactory;

public class PaymentApplicationService {
	
	private final PaymentProviderFactoryRegistry registry;
	
	public PaymentApplicationService(PaymentProviderFactoryRegistry registry) {
		this.registry = Objects.requireNonNull(registry);
	}
	
	public PaymentReceipt pay(PaymentProvider provider, PaymentRequest request) {
		return registry.get(provider)
				.createPaymentGateway()
				.pay(request);
	}
	
	public RefundReceipt refund(PaymentReceipt originalPayment) {
		PaymentProviderFactory factory = registry.get(originalPayment.provider());
		
		return factory.createRefundGateway()
				.refund(originalPayment);
	}
	
	public TransactionStatus check(PaymentReceipt originalPayment) {
		PaymentProviderFactory factory = registry.get(originalPayment.provider());
		
		return factory.createTransactionInquiry()
				.check(originalPayment);
	}

}
