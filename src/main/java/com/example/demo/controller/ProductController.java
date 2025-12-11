package com.example.demo.controller;

import com.example.demo.module.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService ps;

    @GetMapping("/get")
    public List<Product> getProduct()
    {
       return ps.getAllproduct();

    }
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<String> removeAnalyst(@PathVariable int id)
    {
        return  ResponseEntity.accepted().body("this id is removed");
    }
}
