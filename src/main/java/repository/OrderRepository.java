/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import com.mycompany.exampleorders.model.Order;
import interfaces.IOrderRepository;

/**
 *
 * @author brianda
 */

public class OrderRepository implements IOrderRepository {

    @Override
    public void save(Order order) {
        // Simulación de persistencia
        System.out.println("Pedido guardado");
    }
}
