package com.example.RestaurantProject.inventory.controller;



import com.example.RestaurantProject.inventory.model.InventoryItem;
import com.example.RestaurantProject.inventory.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@CrossOrigin(origins = "*")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // Create
    @PostMapping
    public InventoryItem addItem(@RequestBody InventoryItem item) {
        return inventoryService.createItem(item);
    }

    // Read all
    @GetMapping
    public List<InventoryItem> getAllItems() {
        return inventoryService.getAllItems();
    }

    // Read by ID
    @GetMapping("/{id}")
    public InventoryItem getItemById(@PathVariable Long id) {
        return inventoryService.getItemById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + id));
    }

    // Update
    @PutMapping("/{id}")
    public InventoryItem updateItem(@PathVariable Long id, @RequestBody InventoryItem item) {
        return inventoryService.updateItem(id, item);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        inventoryService.deleteItem(id);
        return "Item deleted with ID: " + id;
    }
}

