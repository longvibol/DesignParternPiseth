package com.pisethjava.abstractfactory;

public interface PaymentGateway {
	PaymentReceipt pay(PaymentRequest request);
}
