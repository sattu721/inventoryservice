package com.ecommerce.inventoryservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.inventoryservice.entity.Inventory;
import com.ecommerce.inventoryservice.service.InventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @GetMapping("/check/{productId}/{qty}")
    public boolean checkStock(@PathVariable Long productId,
                              @PathVariable int qty) {
        return service.isInStock(productId, qty);
    }

    @PostMapping("/reduce/{productId}/{qty}")
    public void reduceStock(@PathVariable Long productId,
                            @PathVariable int qty) {
        service.reduceStock(productId, qty);
    }
    
    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return service.addInventory(inventory);
    }
}

