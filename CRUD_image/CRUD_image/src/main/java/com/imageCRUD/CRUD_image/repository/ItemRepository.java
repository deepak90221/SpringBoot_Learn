package com.imageCRUD.CRUD_image.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.imageCRUD.CRUD_image.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
