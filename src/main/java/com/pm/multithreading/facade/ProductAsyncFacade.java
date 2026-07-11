package com.pm.multithreading.facade;

import com.pm.multithreading.dto.ProductDetailsDTO;
import com.pm.multithreading.entity.Inventory;
import com.pm.multithreading.entity.Price;
import com.pm.multithreading.entity.Product;
import com.pm.multithreading.service.InventoryService;
import com.pm.multithreading.service.PriceService;
import com.pm.multithreading.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.cfg.Compatibility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;


@Component
@Slf4j
public class ProductAsyncFacade {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private PriceService priceService;

    public CompletableFuture<Product> getProductById(Long productId){
        return CompletableFuture.supplyAsync(()-> productService.findById(productId));
    }
    public CompletableFuture<Price> getPriceByProductId(Long productId){
        return CompletableFuture.supplyAsync(()-> priceService.getPriceByProductId(productId));
    }
    public CompletableFuture<Inventory> getInventoryByProductId(Long productId){
        return CompletableFuture.supplyAsync(()-> inventoryService.getInventoryByProductId(productId));
    }

    public ProductDetailsDTO getProductDetails(Long productId) {
        log.info("Inside Facade ASync call");
        //fetch product
        CompletableFuture<Product> productFuture = getProductById(productId);

        //fetch price
        CompletableFuture<Price> priceFuture = getPriceByProductId(productId);

        //fetch inventory
        CompletableFuture<Inventory> inventoryFuture = getInventoryByProductId(productId);

        //wait for all future to complete
        CompletableFuture.allOf(productFuture,priceFuture,inventoryFuture);

        //combine the result
        Product product = productFuture.join();
        Price price = priceFuture.join();
        Inventory inventory = inventoryFuture.join();

        return new ProductDetailsDTO(product.getId(),product.getCategory_id().getName(), product.getName(),
                product.getDescription(), price.getPrice(),inventory.getAvailable_quantity(),inventory.getStatus());
    }
}
