package ra.edu.ex5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.ex5.model.CheckoutRequest;
import ra.edu.ex5.model.Order;
import ra.edu.ex5.repository.OrderRepository;

@Slf4j
@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private PaymentService paymentService;
    @Autowired
    private InventoryService inventoryService;

    public Order checkout(CheckoutRequest req) {
        log.info("Bắt đầu tiến trình Checkout cho đơn hàng {}", req.getOrderCode());

        Order order = new Order();
        order.setOrderCode(req.getOrderCode());
        order.setTotalAmount(req.getAmount());
        order.setStatus("PENDING");
        orderRepository.save(order);

        paymentService.processPayment(req.getOrderCode(), req.getAmount());
        inventoryService.updateInventory(req.getOrderCode());

        order.setStatus("SUCCESS");
        orderRepository.save(order);

        return order;
    }
}

