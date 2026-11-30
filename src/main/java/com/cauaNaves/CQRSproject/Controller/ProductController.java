package com.cauaNaves.CQRSproject.Controller;

import com.cauaNaves.CQRSproject.Api.AddProductCommand;
import com.cauaNaves.CQRSproject.Query.GetProductsQuery;
import com.cauaNaves.CQRSproject.Read_model.ProductSummary;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
public class ProductController {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public ProductController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping("/addProduct")
    public String handle(@RequestBody ProductSummary summary) {
        if (summary.getId() == null || summary.getId().isBlank() || summary.getDescription() == null ||
                summary.getPrice() == null || summary.getStock() == null || summary.getStock() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do produto inválidos.");
        }
        AddProductCommand cmd = new AddProductCommand(summary.getId(), summary.getPrice(), summary.getStock(), summary.getDescription());
        commandGateway.sendAndWait(cmd);
        return "Produto cadastrado com sucesso.";
    }

    @GetMapping("/products")
    public CompletableFuture<List<ProductSummary>> getProducts() {
        return queryGateway.query(new GetProductsQuery(), ResponseTypes.multipleInstancesOf(ProductSummary.class));
    }
}
