package com.pm.multithreading.service;


import com.pm.multithreading.entity.Price;

public interface PriceService  {

    Price getPriceByProductId(Long productId);
}
