package com.cauaNaves.CQRSproject.Read_model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor

public class OrderSummary {
    @Id
    private UUID id;
    private Double price;
    private Integer number;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "productId", insertable = false, updatable = false)
    private ProductSummary summary;

    private String productId;

    public OrderSummary(UUID id, Double price, Integer number, String productId) {
        this.id = id;
        this.price = price;
        this.number = number;
        this.productId = productId;
    }
}
