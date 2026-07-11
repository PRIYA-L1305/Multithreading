package com.pm.multithreading.facade;


import com.pm.multithreading.dto.ProductDetailsDTO;
import com.pm.multithreading.entity.Inventory;
import com.pm.multithreading.entity.Price;
import com.pm.multithreading.entity.Product;
import com.pm.multithreading.service.InventoryService;
import com.pm.multithreading.service.PriceService;
import com.pm.multithreading.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProductSyncFacade {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private PriceService priceService;

    //fetch product
    //fetch price
    //fetch inventory
    //return result

    public ProductDetailsDTO getProductDetails(Long productId) {
        log.info("Inside Facade Sync call");
        //fetch product
        Product product = productService.findById(productId);

        //fetch price
        Price price = priceService.getPriceByProductId(productId);

        //fetch inventory
        Inventory inventory = inventoryService.getInventoryByProductId(productId);

        return new ProductDetailsDTO(product.getId(),product.getCategory_id().getName(), product.getName(),
                product.getDescription(), price.getPrice(),inventory.getAvailable_quantity(),inventory.getStatus());
    }
}
