package com.cauaNaves.CQRSproject.Read_model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@NoArgsConstructor
@Data
public class ProductSummary {
    @Id
    private String id;
    private Double price;
    private Integer stock;
    private String description;

    public ProductSummary(String id, String description, Integer stock, Double price) {
        this.id = id;
        this.description = description;
        this.stock = stock;
        this.price = price;
    }
}
