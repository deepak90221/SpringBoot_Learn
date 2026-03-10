package com.storeapp.store_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.storeapp.store_backend.dto.ItemRequestDTO;
import com.storeapp.store_backend.dto.ItemResponseDTO;
import com.storeapp.store_backend.service.ItemService;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "http://localhost:5173")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ItemResponseDTO> create(@RequestBody ItemRequestDTO dto) {
        return ResponseEntity.ok(service.createItem(dto));
    }

    @GetMapping
    public ResponseEntity<List<ItemResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getItemById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemResponseDTO> update(
            @PathVariable Long id,
            @RequestBody ItemRequestDTO dto) {
        return ResponseEntity.ok(service.updateItem(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteItem(id);
        return ResponseEntity.ok("Item deleted successfully");
    }
}
