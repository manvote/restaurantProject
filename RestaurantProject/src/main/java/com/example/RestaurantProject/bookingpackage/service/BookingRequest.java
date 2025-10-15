package com.example.RestaurantProject.bookingpackage.service;

import org.springframework.stereotype.Component;

@Component
public class BookingRequest {
    private int tableNumber;
    private int numberOfMembers;
    private boolean isConfirmed;
    //private List<Long> menusListIds; // IDs of selected menu items

    // Getters and Setters
    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }

    public int getNumberOfMembers() { return numberOfMembers; }
    public void setNumberOfMembers(int numberOfMembers) { this.numberOfMembers = numberOfMembers; }

    public boolean isConfirmed() { return isConfirmed; }
    public void setConfirmed(boolean confirmed) { isConfirmed = confirmed; }

//    public List<Long> getMenusListIds() { return menusListIds; }
//    public void setMenusListIds(List<Long> menusListIds) { this.menusListIds = menusListIds; }
}

