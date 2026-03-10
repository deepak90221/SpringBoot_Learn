package com.imageCRUD.CRUD_image.dto;

import java.util.Base64;
import com.imageCRUD.CRUD_image.entity.Item;

public class ItemResponceDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String image;

    // Constructor to map from entity
    public ItemResponceDTO(Item item) {
        this.id = item.getId();
        this.name = item.getName();
        this.description = item.getDescription();
        this.price = item.getPrice();

        if (item.getImage() != null) {
            this.image = Base64.getEncoder()
                    .encodeToString(item.getImage());
        }
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public String getImage() {
        return image;
    }


}
