package com.example.RestaurantProject.bookingpackage.controller;

import com.example.RestaurantProject.bookingpackage.model.Booking;
import com.example.RestaurantProject.bookingpackage.service.BookingRequest;
import com.example.RestaurantProject.bookingpackage.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;


    @PostMapping("/book")
    public ResponseEntity<?> createBooking(@RequestBody BookingRequest request) {
        try {
            Booking booked = bookingService.createBooking(request);
            return ResponseEntity.ok(booked);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking request){

        return bookingService.updateBooking(id, request);
    }


    @GetMapping("/all")
    public ResponseEntity<List<Booking>> getAllBookings() {

        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/check/{tableNumber}")
    public ResponseEntity<?> checkAvailability(@PathVariable int tableNumber) {
        boolean available = bookingService.isTableAvailable(tableNumber);
        return ResponseEntity.ok("Table " + tableNumber + " available: " + available);
    }
    // Delete
    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "Item deleted with ID: " + id;
    }
}
