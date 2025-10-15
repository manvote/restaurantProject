package com.example.RestaurantProject.bookingpackage.repository;

import com.example.RestaurantProject.bookingpackage.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
