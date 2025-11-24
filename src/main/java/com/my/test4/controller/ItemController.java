package com.my.test4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.my.test4.model.Item;
import com.my.test4.repository.ItemRepository;

@RestController
public class ItemController {
    
     @Autowired
    private ItemRepository repository;

    //http://localhost:8080/items?page=0&size=10&sort=name,asc
    @GetMapping("/items")
    public Page<Item> getItems(Pageable pageable) {
        return repository.findAll(pageable);
    }
}
