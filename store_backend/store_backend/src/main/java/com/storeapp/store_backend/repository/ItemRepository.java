package com.storeapp.store_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storeapp.store_backend.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long>{

	
}
