package com.pisethjava.abstractfactory.api;

import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.RefundReceipt;

public interface RefundGateway {

	RefundReceipt refund(PaymentReceipt originalPayment);
}
