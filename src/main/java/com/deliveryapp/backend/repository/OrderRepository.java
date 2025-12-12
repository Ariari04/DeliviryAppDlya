package com.deliveryapp.backend.repository;

import com.deliveryapp.backend.enums.OrderStatus;
import com.deliveryapp.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Integer> {
    List<Order> findByUserId(Integer userId);
    List<Order> findByCourierId(Integer courierId);
    List<Order> findByOrderStatus(OrderStatus status);
    List<Order> findByOrderStatusAndCourierIdIsNull(OrderStatus status);
}
