/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleorders.service;

import com.mycompany.exampleorders.model.Order;
import interfaces.IOrderRepository;
import repository.OrderRepository;

/**
 *
 * @author brianda
 */
public class OrderService {
     private IOrderRepository repository;

    public OrderService(IOrderRepository repository) {
        this.repository = repository;
    }

    public double processOrder(Order order) {
        double total = order.calculateTotal();

        if (total > 10_000) {
            total = total * 0.9; // 10% descuento
        }

        repository.save(order);
        return total;
    }
}
