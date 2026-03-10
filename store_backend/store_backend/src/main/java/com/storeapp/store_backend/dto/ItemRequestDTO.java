package com.storeapp.store_backend.dto;

public class ItemRequestDTO {

    private String name;
    private String description;
    private Double price;
    private String image; // base64 string

    public ItemRequestDTO() {
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public String getImage() { return image; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(Double price) { this.price = price; }
    public void setImage(String image) { this.image = image; }
}
