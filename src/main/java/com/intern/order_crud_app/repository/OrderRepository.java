package com.intern.order_crud_app.repository;

import com.intern.order_crud_app.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}