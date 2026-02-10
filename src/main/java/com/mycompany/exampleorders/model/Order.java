/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exampleorders.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author brianda
 */
public class Order {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        return products.stream()
                .mapToDouble(Product::getSubtotal)
                .sum();
    }
}
