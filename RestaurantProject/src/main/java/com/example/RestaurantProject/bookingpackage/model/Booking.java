package com.example.RestaurantProject.bookingpackage.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int tableNumber;
    private int numberOfMembers;
    private boolean isConfirmed;

    @OneToMany(mappedBy = "booking")
    private List<BookingMenu> bookingMenus = new ArrayList<>();



    public Booking() {}

    public Booking(int tableNumber, int numberOfMembers, boolean isConfirmed) {
        this.tableNumber = tableNumber;
        this.numberOfMembers = numberOfMembers;
        this.isConfirmed = isConfirmed;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }

    public int getNumberOfMembers() { return numberOfMembers; }
    public void setNumberOfMembers(int numberOfMembers) { this.numberOfMembers = numberOfMembers; }

    public boolean isConfirmed() { return isConfirmed; }
    public void setConfirmed(boolean confirmed) { isConfirmed = confirmed; }

    public List<BookingMenu> getBookingMenus() { return bookingMenus; }
    public void setBookingMenus(List<BookingMenu> menus) { this.bookingMenus = menus; }
}



