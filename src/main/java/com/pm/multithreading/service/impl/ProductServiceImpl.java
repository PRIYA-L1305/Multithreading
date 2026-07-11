package com.pm.multithreading.service.impl;

import com.pm.multithreading.entity.Product;
import com.pm.multithreading.repository.ProductRepository;
import com.pm.multithreading.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    protected ProductServiceImpl(ProductRepository productRepository) { this.productRepository = productRepository; }

    @Override
    public Product findById(Long productId) {
        log.info("Service request to fetch product by ID: {}", productId);
        addDelay();
        return productRepository.findById(productId).orElse(null);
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
