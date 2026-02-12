/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleorders.service;

import com.mycompany.exampleorders.model.Order;
import interfaces.IDiscountService;
import interfaces.IOrderRepository;
import interfaces.IPaymentGateway;

/**
 *
 * @author brianda
 */
public class CheckoutService {
    private IDiscountService discountService;
    private IPaymentGateway paymentGateway;
    private IOrderRepository repository;

    public CheckoutService(IDiscountService discountService,
                           IPaymentGateway paymentGateway,
                           IOrderRepository repository) {
        this.discountService = discountService;
        this.paymentGateway = paymentGateway;
        this.repository = repository;
    }

    public boolean checkout(Order order) {

        double total = order.calculateTotal();

        double discountedTotal = discountService.applyDiscount(total);

        boolean paymentSuccess = paymentGateway.charge(discountedTotal);

        if (!paymentSuccess) {
            return false;
        }

        repository.save(order);

        return true;
    }
}
