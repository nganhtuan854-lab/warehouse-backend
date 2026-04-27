package com.warehouse.warehousebackend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "product")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;    // ProductID

    private String sku;
    private String name;
    private String description;
    private Integer supplierId;   // supplier_id

    @Column(name = "Category_ID")
    private Integer categoryId;

    private Integer reorderLevel; // reorder_level
    private BigDecimal length;
    private BigDecimal width;
    private BigDecimal height;
    private BigDecimal weight;
    private String unitOfMeasure; // unit_of_measure
}