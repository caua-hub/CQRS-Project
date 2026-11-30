package com.cauaNaves.CQRSproject.Query;


import com.cauaNaves.CQRSproject.Api.ProductAddedEvent;
import com.cauaNaves.CQRSproject.Api.StockUpdatedEvent;
import com.cauaNaves.CQRSproject.Read_model.ProductSummary;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductProjector {

    private final ProductSummaryRepository repository;

    public ProductProjector(ProductSummaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(ProductAddedEvent evt) {
        ProductSummary summary = new ProductSummary(
                evt.getId(),
                evt.getDescription(),
                evt.getStock(),
                evt.getPrice());
        repository.save(summary);

    }

    @EventHandler
    public void on(StockUpdatedEvent evt) {
        ProductSummary summary = repository.findById(evt.getId()).orElse(null);
        if (summary == null) {
            return;
        }
        summary.setStock(summary.getStock() - evt.getStock());
        repository.save(summary);
    }

    @QueryHandler
    public List<ProductSummary> handle(GetProductsQuery query){
        return repository.findAll();
    }

}
