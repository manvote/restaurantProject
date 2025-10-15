package com.example.RestaurantProject.bookingpackage.repository;

import com.example.RestaurantProject.bookingpackage.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface MenuRepository extends JpaRepository<Menu, Long> {
}
