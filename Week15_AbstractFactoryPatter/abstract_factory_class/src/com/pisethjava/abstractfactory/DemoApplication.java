package com.pisethjava.abstractfactory;

import java.math.BigDecimal;
import java.util.List;

import com.pisethjava.abstractfactory.provider.aba.AbaPaymentProviderFactory;
import com.pisethjava.abstractfactory.provider.acleda.AcledaPaymentProviderFactory;

public class DemoApplication {

	public static void main(String[] args) {
		PaymentProviderFactoryRegistry registry = new PaymentProviderFactoryRegistry(
				List.of(new AbaPaymentProviderFactory(), new AcledaPaymentProviderFactory())
				);
		PaymentApplicationService service = new PaymentApplicationService(registry);
		
		PaymentReceipt receipt = service.pay(
				PaymentProvider.ABA, 
				new PaymentRequest("ORDER-1001", new BigDecimal("25.00"))
		);
		
		System.out.println("Payment: " + receipt);
		System.out.println("Status: " + service.check(receipt));
		System.out.println("Refund: " + service.refund(receipt));

	}

}
