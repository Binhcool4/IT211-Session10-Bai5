package ra.edu.ex5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryService {
    public void updateInventory(String orderCode) {
        log.info("Bắt đầu trừ kho cho đơn hàng {}", orderCode);
        throw new RuntimeException("Inventory Update Failed");
    }
}

