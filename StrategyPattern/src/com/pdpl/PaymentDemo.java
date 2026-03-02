package com.pdpl;

import com.pdpl.context.ShoppingCart;
import com.pdpl.strategies.CreditCardPayment;
import com.pdpl.strategies.EWalletPayment;

public class PaymentDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        
        // Menggunakan strategi kartu kredit
        cart.processPayment(new CreditCardPayment(), 150000);
        
        // Menggunakan strategi e-wallet
        cart.processPayment(new EWalletPayment(), 50000);
    }
}
