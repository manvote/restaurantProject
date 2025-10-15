package com.example.RestaurantProject.inventory.repository;




import com.example.RestaurantProject.inventory.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
}

