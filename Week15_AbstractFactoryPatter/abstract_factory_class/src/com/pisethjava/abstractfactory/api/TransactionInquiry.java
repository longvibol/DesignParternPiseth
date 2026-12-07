package com.pisethjava.abstractfactory.api;

import com.pisethjava.abstractfactory.PaymentReceipt;
import com.pisethjava.abstractfactory.TransactionStatus;

public interface TransactionInquiry {
	
	TransactionStatus check(PaymentReceipt originalPayment);

}
