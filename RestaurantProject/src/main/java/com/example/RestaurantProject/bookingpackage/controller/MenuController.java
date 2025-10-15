package com.example.RestaurantProject.bookingpackage.controller;


import com.example.RestaurantProject.bookingpackage.model.*;
import com.example.RestaurantProject.bookingpackage.repository.BookingMenuRepository;
import com.example.RestaurantProject.bookingpackage.repository.BookingRepository;
import com.example.RestaurantProject.bookingpackage.repository.CategoryRepository;
import com.example.RestaurantProject.bookingpackage.repository.MenuRepository;
import com.example.RestaurantProject.bookingpackage.service.MenuRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@CrossOrigin
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private MenuRepository menuRepository;

    @Autowired
    private BookingMenuRepository bookingMenuRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @PostMapping("/{bookingId}")
    public String bookMenu(@PathVariable Long bookingId,
                           @RequestBody MenuRequest request) {

        // find booking
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            return "Booking not found with ID: " + bookingId;
        }
        Booking booking = bookingOpt.get();

        // save menus with quantities
        for (MenuRequest.MenuItemRequest item : request.getMenus()) {
            Optional<Menu> menuOpt = menuRepository.findById(item.getMenuId());
            if (menuOpt.isEmpty()) {
                return "Menu not found with ID: " + item.getMenuId();
            }
            Menu menu = menuOpt.get();

            BookingMenu bookingMenu = new BookingMenu(booking, menu, item.getQuantity());
            bookingMenuRepository.save(bookingMenu);
        }

        return "Menus booked successfully for booking ID " + bookingId;
    }

    @GetMapping("/categories")
    public List<Category> getAllCategoriesWithMenus() {
        return categoryRepository.findAll();
    }
    @GetMapping("/menus")
    public List<Menu> getAllMenus() {
        return menuRepository.findAll();
    }

    @GetMapping("/catmenus")
    public List<MenuDTO> getAllcatMenus() {
        return menuRepository.findAll()
                .stream()
                .map(menu -> new MenuDTO(
                        menu.getId(),
                        menu.getName(),
                        menu.getPrice(),
                        menu.getImage(),
                        menu.getCategory().getId()
                ))
                .collect(Collectors.toList());
    }






}

