package com.example.demo.service;

import com.example.demo.module.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProductService {

    public List<Product> getAllproduct(){
        return List.of(new Product(1,"ankita"),new Product(2,"deore"));
    }
}
