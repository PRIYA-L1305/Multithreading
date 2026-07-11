package com.pm.multithreading.repository;


import com.pm.multithreading.entity.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PriceRepository extends JpaRepository<Price,Long> {
    Optional<Price> findByProductId(Long productId);
}
