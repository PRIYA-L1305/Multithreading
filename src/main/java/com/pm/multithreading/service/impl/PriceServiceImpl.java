package com.pm.multithreading.service.impl;

import com.pm.multithreading.entity.Price;
import com.pm.multithreading.repository.PriceRepository;
import com.pm.multithreading.service.PriceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PriceServiceImpl implements PriceService {

    private final PriceRepository  priceRepository;

    public PriceServiceImpl(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    @Override
    public Price getPriceByProductId(Long productId) {
        log.info("Service request to fetch Price by product ID: {}", productId);
        addDelay();
        return priceRepository.findByProductId(productId).orElse(null);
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
