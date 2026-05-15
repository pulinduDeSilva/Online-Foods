package lk.ijse.onlinefoods.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lk.ijse.onlinefoods.dao.OrderDao;
import lk.ijse.onlinefoods.dao.PaymentDao;
import lk.ijse.onlinefoods.entities.Payment;
import lk.ijse.onlinefoods.enums.PaymentStatus;
import lk.ijse.onlinefoods.exception.ResourceNotFoundException;
import lk.ijse.onlinefoods.service.PaymentService;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentServiceImpl.class);

    private final PaymentDao paymentDao;
    private final OrderDao orderDao;

    @Override
    public Payment getPaymentByOrderId(Long orderId) {
        return paymentDao.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found for order: " + orderId));
    }

    @Override
    public Payment createPendingPayment(Long orderId) {
        var order = orderDao.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));

        Payment payment = paymentDao.findByOrderId(orderId)
                .orElse(Payment.builder()
                        .order(order)
                        .amount(order.getTotalAmount())
                        .status(PaymentStatus.PENDING)
                        .build());

        payment.setAmount(order.getTotalAmount());
        payment.setStatus(PaymentStatus.PENDING);
        log.info("Created/updated pending payment for order {}", orderId);
        return paymentDao.save(payment);
    }

    @Override
    public Payment updatePaymentStatus(Long paymentId, PaymentStatus status) {
        Payment payment = paymentDao.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + paymentId));
        payment.setStatus(status);
        log.info("Payment {} status changed to {}", paymentId, status);
        return paymentDao.save(payment);
    }
}
