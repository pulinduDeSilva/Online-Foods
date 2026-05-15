package lk.ijse.onlinefoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lk.ijse.onlinefoods.entities.OrderItem;

@Repository
public interface OrderItemDao extends JpaRepository<OrderItem, Long> {
}
