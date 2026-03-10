package com.imageCRUD.CRUD_image.service;


import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.imageCRUD.CRUD_image.dto.ItemRequestDTO;
import com.imageCRUD.CRUD_image.dto.ItemResponceDTO;
import com.imageCRUD.CRUD_image.entity.Item;
import com.imageCRUD.CRUD_image.repository.ItemRepository;


@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public ItemResponceDTO createItem(ItemRequestDTO dto) {

        Item item = new Item();
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            item.setImage(Base64.getDecoder()
                    .decode(dto.getImage()));
        }

        return new ItemResponceDTO(repo.save(item));
    }

    public ItemResponceDTO updateItem(Long id, ItemRequestDTO dto) {

        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            item.setImage(Base64.getDecoder()
                    .decode(dto.getImage()));
        }

        return new ItemResponceDTO(repo.save(item));
    }

    public List<ItemResponceDTO> getAllItems() {
        return repo.findAll()
                .stream()
                .map(ItemResponceDTO::new)
                .collect(Collectors.toList());
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }
}
