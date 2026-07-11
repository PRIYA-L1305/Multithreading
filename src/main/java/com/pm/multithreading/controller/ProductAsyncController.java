package com.pm.multithreading.controller;


import com.pm.multithreading.dto.ProductDetailsDTO;
import com.pm.multithreading.facade.ProductAsyncFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/async/products")
@Slf4j
public class ProductAsyncController {

    private final ProductAsyncFacade productAsyncFacade;

    public ProductAsyncController(ProductAsyncFacade productAsyncFacade) {
        this.productAsyncFacade = productAsyncFacade;
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductDetailsDTO> getProductById(@PathVariable Long id){
        log.info("Inside Product Async Controller");
        ProductDetailsDTO response = productAsyncFacade.getProductDetails(id);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }


}