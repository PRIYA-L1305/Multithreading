package com.pm.multithreading.service;

import com.pm.multithreading.entity.Inventory;

public interface InventoryService {

    Inventory getInventoryByProductId(Long productId);
}
