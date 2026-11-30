package com.cauaNaves.CQRSproject.Query;

import com.cauaNaves.CQRSproject.Api.OrderCreatedEvent;
import com.cauaNaves.CQRSproject.Api.StockUpdatedEvent;
import com.cauaNaves.CQRSproject.Read_model.OrderSummary;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.gateway.EventGateway;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderProjector {

    private EventGateway eventGateway;
    private final OrderSummaryRepository repository;

    public OrderProjector(EventGateway eventGateway, OrderSummaryRepository repository) {
        this.eventGateway = eventGateway;
        this.repository = repository;
    }

    @EventHandler
    public void on(OrderCreatedEvent evt){
        OrderSummary summary = new OrderSummary(
                evt.getOrderId(),
                evt.getPrice(),
                evt.getNumber(),
                evt.getProductId()
        );

        repository.save(summary);

        StockUpdatedEvent event = new StockUpdatedEvent(evt.getProductId(), evt.getNumber());
        eventGateway.publish(event);
    }

    @QueryHandler
    public List<OrderSummary> handle(GetOrdensQuery qry) {
        return repository.findAll();
    }
}
