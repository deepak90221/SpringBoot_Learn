package com.imageCRUD.CRUD_image.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.imageCRUD.CRUD_image.dto.ItemRequestDTO;
import com.imageCRUD.CRUD_image.dto.ItemResponceDTO;
import com.imageCRUD.CRUD_image.service.ItemService;
;

@RestController
@RequestMapping("/api/itemlist")
@CrossOrigin(origins = "http://localhost:5173")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public ItemResponceDTO createItem(@RequestBody ItemRequestDTO dto) {
        return service.createItem(dto);
    }

    @PutMapping("/{id}")
    public ItemResponceDTO updateItem(@PathVariable Long id,
                                      @RequestBody ItemRequestDTO dto) {
        return service.updateItem(id, dto);
    }

    @GetMapping
    public List<ItemResponceDTO> getAllItems() {
        return service.getAllItems();
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
    }
}
