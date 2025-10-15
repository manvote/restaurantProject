package com.example.RestaurantProject.bookingpackage.model;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_menu")
public class BookingMenu {

    @EmbeddedId
    private BookingMenuId id;

    @ManyToOne
    @MapsId("bookingId")  // maps this field to bookingId inside BookingMenuId
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne
    @MapsId("menuId")  // maps this field to menuId inside BookingMenuId
    @JoinColumn(name = "menu_id")
    private Menu menu;

    private int quantity;

    public BookingMenu() {}

    public BookingMenu(Booking booking, Menu menu, int quantity) {
        this.booking = booking;
        this.menu = menu;
        this.quantity = quantity;
        this.id = new BookingMenuId(booking.getId(), menu.getId());


    }

    // Getters & setters
    public BookingMenuId getId() {
        return id;
    }

    public void setId(BookingMenuId id) {
        this.id = id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

