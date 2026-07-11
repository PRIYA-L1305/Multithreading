package com.pm.multithreading.service.impl;


import com.pm.multithreading.entity.Inventory;
import com.pm.multithreading.repository.InventoryRepository;
import com.pm.multithreading.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    InventoryServiceImpl(InventoryRepository inventoryRepository) { this.inventoryRepository = inventoryRepository; }

    @Override
    public Inventory getInventoryByProductId(Long productId) {
        log.info("Service request to fetch Inventory by product ID: {}", productId);
        addDelay();
        return inventoryRepository.findByProductId(productId).orElse(null);
    }

    //Adding 2s delay
    private void addDelay() {
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
