package com.pisethjava.abstractfactory;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import com.pisethjava.abstractfactory.api.PaymentProviderFactory;

public class PaymentProviderFactoryRegistry {
	
	private final Map<PaymentProvider, PaymentProviderFactory> factories;
	
	public PaymentProviderFactoryRegistry(Collection<PaymentProviderFactory> providers) {
		Objects.requireNonNull(providers, "providers is required");
		
		Map<PaymentProvider, PaymentProviderFactory> registered = new EnumMap<>(PaymentProvider.class);
		
		for (PaymentProviderFactory factory : providers) {
			Objects.requireNonNull(factory, "factory is required");
			
			if (registered.putIfAbsent(factory.provider(), factory) != null) {
				throw new IllegalArgumentException("Duplicate factory for " + factory.provider());
			}
		}		
		
		this.factories = Map.copyOf(registered);
	}
	
	public PaymentProviderFactory get(PaymentProvider provider) {
		PaymentProviderFactory factory = factories.get(Objects.requireNonNull(provider));
		if(factory == null) {
			throw new IllegalArgumentException("Unsupported provider: " + provider);
		}
		return factory;
	}

}
