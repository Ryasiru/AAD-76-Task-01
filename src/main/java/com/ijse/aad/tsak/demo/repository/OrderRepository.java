package com.ijse.aad.tsak.demo.repository;

import com.ijse.aad.tsak.demo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {

    @Query(value = "SELECT * FROM orders o " +
            "JOIN customer c ON o.customer_customer_id = c.customer_id " +
            "WHERE (?1 IS NULL OR c.customer_name LIKE %?1%)",nativeQuery = true)
    List<Order> filterOrders(String customerName);

    @Query(value = "SELECT o FROM Order o " +
            "JOIN Customer c ON o.customer = c " +
            "WHERE (?1=0L OR c.customerId=?1)")
    List<Order> filterOrdersJPQL(long customerId);

    @Query(value = "SELECT o FROM Order o " +
            "WHERE (?1=0L OR o.customer.customerId=?1)")
    List<Order> filterOrdersJPQLAdvance(long customerId);
}
