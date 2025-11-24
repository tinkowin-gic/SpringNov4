package com.my.test4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.my.test4.services.ProductService;

@RestController
public class TestController {
    
     private final ProductService service;

    public TestController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/test/{id}")
    public String test(@PathVariable int id) {
        return service.getExpensiveResult(id);
    }
}
