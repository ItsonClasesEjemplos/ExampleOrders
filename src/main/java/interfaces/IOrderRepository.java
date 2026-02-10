package interfaces;

import com.mycompany.exampleorders.model.Order;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author brianda
 */
public interface IOrderRepository {
    void save(Order order);
}
