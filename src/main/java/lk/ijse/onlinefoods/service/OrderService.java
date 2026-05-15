package lk.ijse.onlinefoods.service;

import java.util.List;

import lk.ijse.onlinefoods.entities.Order;
import lk.ijse.onlinefoods.enums.OrderStatus;

public interface OrderService {
    Order checkout(String userId);
    Order updateOrderStatus(Long orderId, OrderStatus nextStatus, String adminId);
    List<Order> getOrdersForUser(String userId);
    List<Order> getAllOrders(String adminId);
}
