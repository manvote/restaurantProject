package com.example.RestaurantProject.bookingpackage.model;

import java.math.BigDecimal;

public class MenuDTO {
    private Long id;
    private String name;
    private BigDecimal price;
    private byte[] image;
    private Long categoryId;

    // No-args constructor
    public MenuDTO() {}

    // All-args constructor
    public MenuDTO(Long id, String name, BigDecimal price, byte[] image, Long categoryId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.categoryId = categoryId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
