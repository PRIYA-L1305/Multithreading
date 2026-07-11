package com.pm.multithreading.controller;


import com.pm.multithreading.dto.ProductDetailsDTO;
import com.pm.multithreading.entity.Product;
import com.pm.multithreading.facade.ProductSyncFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/sync/products")
@Slf4j
public class ProductController {

    private final ProductSyncFacade productSyncFacade;
    public ProductController(ProductSyncFacade productSyncFacade) {
        this.productSyncFacade = productSyncFacade;
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDetailsDTO> getProductById(@PathVariable Long id){
        log.info("Inside Product Controller");
        ProductDetailsDTO response = productSyncFacade.getProductDetails(id);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }


}
