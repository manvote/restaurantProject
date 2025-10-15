package com.example.RestaurantProject.bookingpackage.model;

import java.io.Serializable;
import java.util.Objects;

public class BookingMenuId implements Serializable {

    private Long bookingId;
    private Long menuId;

    public BookingMenuId() {}

    public BookingMenuId(Long bookingId, Long menuId) {
        this.bookingId = bookingId;
        this.menuId = menuId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingMenuId)) return false;
        BookingMenuId that = (BookingMenuId) o;
        return Objects.equals(bookingId, that.bookingId) &&
                Objects.equals(menuId, that.menuId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, menuId);
    }
}


