package com.project.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.ecommerce.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}
