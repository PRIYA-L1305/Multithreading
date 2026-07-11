package com.pm.multithreading.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id",nullable = false)
    private Long productId;

    private String warehouse_id;

    @Column(name = "available_quantity")
    private Long available_quantity;

    @Column(name = "reserved_quantity")
    private Long reserved_quantity;

    private String status;
}
