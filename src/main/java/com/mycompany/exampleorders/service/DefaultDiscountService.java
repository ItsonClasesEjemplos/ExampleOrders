/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleorders.service;

import interfaces.IDiscountService;

/**
 *
 * @author brianda
 */
public class DefaultDiscountService implements IDiscountService  {
    @Override
    public double applyDiscount(double total) {
        if (total > 5000) {
            return total * 0.95; // 5% descuento
        }
        return total;
    }
}
