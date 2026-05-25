package ra.edu.ex5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentService {
    public void processPayment(String orderCode, Double amount) {
        log.info("Thực hiện trừ tiền thành công cho đơn hàng {}", orderCode);
    }
}

