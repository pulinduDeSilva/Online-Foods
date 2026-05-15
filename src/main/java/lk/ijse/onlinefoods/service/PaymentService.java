package lk.ijse.onlinefoods.service;

import lk.ijse.onlinefoods.entities.Payment;
import lk.ijse.onlinefoods.enums.PaymentStatus;

public interface PaymentService {
    Payment getPaymentByOrderId(Long orderId);
    Payment createPendingPayment(Long orderId);
    Payment updatePaymentStatus(Long paymentId, PaymentStatus status);
}
