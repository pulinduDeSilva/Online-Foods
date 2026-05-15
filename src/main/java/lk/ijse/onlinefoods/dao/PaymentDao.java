package lk.ijse.onlinefoods.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lk.ijse.onlinefoods.entities.Payment;

@Repository
public interface PaymentDao extends JpaRepository<Payment, Long> {
    Optional<Payment> findByOrderId(Long orderId);
}
