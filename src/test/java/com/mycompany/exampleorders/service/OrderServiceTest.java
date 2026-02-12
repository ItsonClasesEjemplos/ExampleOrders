/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.exampleorders.service;

import com.mycompany.exampleorders.model.Order;
import com.mycompany.exampleorders.model.Product;
import interfaces.IOrderRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import repository.OrderRepository;
import static org.mockito.Mockito.*;

/**
 *
 * @author brianda
 */
public class OrderServiceTest {

    public OrderServiceTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of processOrder method, of class OrderService.
     */
    @Test
    public void testProcessOrder() {

        Order order = new Order();
        order.addProduct(new Product("name", 10, 1));

        IOrderRepository repo = mock(IOrderRepository.class);

        OrderService instance = new OrderService(repo);

        double result = instance.processOrder(order);

        assertEquals(10, result);
    }

}
