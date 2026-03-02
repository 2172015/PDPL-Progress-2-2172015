package com.pdpl.context;

import com.pdpl.strategies.PaymentStrategy;

public class ShoppingCart {
    public void processPayment(PaymentStrategy strategy, int amount) {
        strategy.pay(amount);
    }
}
