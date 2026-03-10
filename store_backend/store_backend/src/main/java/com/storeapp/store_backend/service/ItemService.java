package com.storeapp.store_backend.service;

import java.util.List;
import java.util.Base64;

import org.springframework.stereotype.Service;

import com.storeapp.store_backend.dto.ItemRequestDTO;
import com.storeapp.store_backend.dto.ItemResponseDTO;
import com.storeapp.store_backend.entity.Item;
import com.storeapp.store_backend.repository.ItemRepository;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    // ✅ CREATE
    public ItemResponseDTO createItem(ItemRequestDTO dto) {

        Item item = new Item();
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            item.setImage(Base64.getDecoder().decode(dto.getImage()));
        }

        return new ItemResponseDTO(repo.save(item));
    }

    // ✅ READ ALL
    public List<ItemResponseDTO> getAllItems() {
        return repo.findAll()
                .stream()
                .map(ItemResponseDTO::new)
                .toList();
    }

    // ✅ READ BY ID
    public ItemResponseDTO getItemById(Long id) {
        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        return new ItemResponseDTO(item);
    }

    // ✅ UPDATE
    public ItemResponseDTO updateItem(Long id, ItemRequestDTO dto) {

        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());

        // Update image only if provided
        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            item.setImage(Base64.getDecoder().decode(dto.getImage()));
        }

        return new ItemResponseDTO(repo.save(item));
    }

    // ✅ DELETE
    public void deleteItem(Long id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("Item not found with id: " + id);
        }

        repo.deleteById(id);
    }
}
