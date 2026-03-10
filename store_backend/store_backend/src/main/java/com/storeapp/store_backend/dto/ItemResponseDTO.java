package com.storeapp.store_backend.dto;

import java.util.Base64;
import com.storeapp.store_backend.entity.Item;

public class ItemResponseDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private String image;

    public ItemResponseDTO() {
    }

    // Constructor with mapping
    public ItemResponseDTO(Item item) {
        this.id = item.getId();
        this.name = item.getName();
        this.description = item.getDescription();
        this.price = item.getPrice();

        if (item.getImage() != null) {
            this.image = Base64.getEncoder()
                    .encodeToString(item.getImage());
        }
    }

    // ✅ REQUIRED GETTERS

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
