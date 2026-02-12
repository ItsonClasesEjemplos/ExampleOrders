/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.exampleorders.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author brianda
 */
public class OrderTest {
    
    public OrderTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }
    

    /**
     * Test of addProduct method, of class Order.
     */
    @org.junit.jupiter.api.Test
    public void testAddProduct() {
        System.out.println("addProduct");
        double price = 30;
        Product product = new Product("TAMAL", price, 1);
        Order instance = new Order();
        instance.addProduct(product);
        
        double total = instance.calculateTotal();
        
        assertEquals(total, price);   
    }
   

    @org.junit.jupiter.api.Test
    public void testCalculateTotal() {
        System.out.println("calculateTotal");
        Order instance = new Order();
        double expResult = 0.0;
        double result = instance.calculateTotal();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
    }
    
}
