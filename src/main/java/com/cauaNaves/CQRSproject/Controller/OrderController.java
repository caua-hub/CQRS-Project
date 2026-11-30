package com.cauaNaves.CQRSproject.Controller;

import com.cauaNaves.CQRSproject.Api.CreateOrderCommand;
import com.cauaNaves.CQRSproject.Query.GetOrdensQuery;
import com.cauaNaves.CQRSproject.Read_model.OrderSummary;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
public class OrderController {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public OrderController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping("/CreateOrder")
    public CompletableFuture<String> handle(@RequestBody OrderSummary summary) {
        if (summary.getProductId() == null || summary.getProductId().isBlank() ||
                summary.getNumber() == null || summary.getNumber() < 1 || summary.getPrice() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do pedido inválidos.");
        }
        CreateOrderCommand cmd = new CreateOrderCommand(
                UUID.randomUUID(), summary.getPrice(), summary.getNumber(), summary.getProductId());
        return commandGateway.send(cmd).thenApply(result -> "Pedido enviado com sucesso.");
    }

    @GetMapping("/orders")
    public CompletableFuture<List<OrderSummary>> getOrders() {
        return queryGateway.query(new GetOrdensQuery(), ResponseTypes.multipleInstancesOf(OrderSummary.class));
    }
}
