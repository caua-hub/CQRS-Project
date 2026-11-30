package com.cauaNaves.CQRSproject.Write_model;

import com.cauaNaves.CQRSproject.Api.AddProductCommand;
import com.cauaNaves.CQRSproject.Api.ProductAddedEvent;
import com.cauaNaves.CQRSproject.Api.StockUpdatedEvent;
import com.cauaNaves.CQRSproject.Api.UpdateStockCommand;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class Product {
    @AggregateIdentifier
    private String id;
    private Double price;
    private Integer stock;
    private String descriction;

    public Product() {
    }

    @CommandHandler
    public Product(AddProductCommand cmd) {
        apply(new ProductAddedEvent(
                cmd.getId(),
                cmd.getPrice(),
                cmd.getStock(),
                cmd.getDescription()
        ));
    }

    @CommandHandler
    public void handle(UpdateStockCommand cmd) {
        if(this.stock >= cmd.getStock()) {
            apply(new StockUpdatedEvent(
                    cmd.getId(),
                    cmd.getStock()));
        } else {
            throw new RuntimeException("Not found in stock!");
        }
    }

    @EventSourcingHandler
    public void on(StockUpdatedEvent evt) {
        id = evt.getId();
        stock = stock - evt.getStock();
    }

    @EventSourcingHandler
    public void on(ProductAddedEvent evt) {
        id = evt.getId();
        price = evt.getPrice();
        stock = evt.getStock();
        descriction = evt.getDescription();
    }
}
