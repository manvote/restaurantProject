package com.example.RestaurantProject.bookingpackage.service;

import com.example.RestaurantProject.bookingpackage.model.Booking;
import com.example.RestaurantProject.bookingpackage.repository.BookingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // If you want to add menu linking, uncomment this later
    // @Autowired
    // private MenuRepository menuRepository;
    // @Autowired
    // private BookingMenuRepository bookingMenuRepository;

    private final int TOTAL_TABLES = 50;

    @Transactional
    public Booking createBooking(BookingRequest request) {
        // 1️⃣ check if table is already booked
        if (bookingRepository.existsByTableNumber(request.getTableNumber())) {
            throw new RuntimeException("Table " + request.getTableNumber() + " is already booked.");
        }

        // 2️⃣ create booking
        Booking booking = new Booking();
        booking.setTableNumber(request.getTableNumber());
        booking.setNumberOfMembers(request.getNumberOfMembers());
        booking.setConfirmed(true);

        // save booking to DB
        return bookingRepository.save(booking);


    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // check if table is available
    public boolean isTableAvailable(int tableNumber) {
        return !bookingRepository.existsByTableNumber(tableNumber);
    }

    public Booking updateBooking(Long id, Booking booking){

        Booking existing = bookingRepository.findById(id).orElseThrow(() -> new RuntimeException("Item not found with ID: " + id));

        existing.setTableNumber(booking.getTableNumber());
        existing.setNumberOfMembers(booking.getNumberOfMembers());



        return bookingRepository.save(existing);

    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
