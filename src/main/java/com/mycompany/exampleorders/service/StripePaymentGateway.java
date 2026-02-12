/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleorders.service;

import interfaces.IPaymentGateway;

/**
 *
 * @author brianda
 */
public class StripePaymentGateway implements IPaymentGateway  {
    @Override
    public boolean charge(double amount) {
        System.out.println("Cobro realizado por $" + amount);
        return true;
    }
}
