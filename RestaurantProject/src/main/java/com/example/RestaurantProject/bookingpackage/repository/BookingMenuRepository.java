package com.example.RestaurantProject.bookingpackage.repository;

import com.example.RestaurantProject.bookingpackage.model.BookingMenu;
import com.example.RestaurantProject.bookingpackage.model.BookingMenuId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingMenuRepository extends JpaRepository<BookingMenu, BookingMenuId> {}

