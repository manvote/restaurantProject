package com.example.RestaurantProject.bookingpackage.service;

import java.util.List;

public class MenuRequest {

    private List<MenuItemRequest> menus;

    public List<MenuItemRequest> getMenus() {
        return menus;
    }

    public void setMenus(List<MenuItemRequest> menus) {
        this.menus = menus;
    }

    // inner static class for each menu item
    public static class MenuItemRequest {
        private Long menuId;
        private int quantity;

        public Long getMenuId() {
            return menuId;
        }

        public void setMenuId(Long menuId) {
            this.menuId = menuId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
}


