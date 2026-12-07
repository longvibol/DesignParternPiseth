package com.pisethjava.abstractfactory.api;

import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.PaymentRequest;

public interface PaymentGateWay {
	
	PaymentReceipt pay(PaymentRequest request);

}
