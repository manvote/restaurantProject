package com.example.RestaurantProject.inventory.service;


import com.example.RestaurantProject.inventory.model.InventoryItem;
import com.example.RestaurantProject.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public InventoryItem createItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }

    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

    public Optional<InventoryItem> getItemById(Long id) {
        return inventoryRepository.findById(id);
    }

    public InventoryItem updateItem(Long id, InventoryItem newItem) {
        InventoryItem existing = inventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + id));

        existing.setName(newItem.getName());
        existing.setQuantity(newItem.getQuantity());
        existing.setUnit(newItem.getUnit());
        existing.setPrice(newItem.getPrice());

        return inventoryRepository.save(existing);
    }

    public void deleteItem(Long id) {
        inventoryRepository.deleteById(id);
    }
}


