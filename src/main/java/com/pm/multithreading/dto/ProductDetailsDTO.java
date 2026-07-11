package com.pm.multithreading.dto;

import com.pm.multithreading.entity.Category;
import com.pm.multithreading.entity.Inventory;
import com.pm.multithreading.entity.Price;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDetailsDTO {

    private Long productId;

    private String category;

    private String name;

    private String description ;

    private Long price;

    private Long available_quantity;

    private String status;


}
