package com.tuorg.pricing;

public interface PricingEngine {
    OrderPricingResult price(OrderPricingRequest request);
}