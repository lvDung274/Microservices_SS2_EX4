package com.example.btvn.models.services;

import com.example.btvn.models.dto.req.ProductReq;
import com.example.btvn.models.dto.response.ProductResponse;
import com.example.btvn.models.entities.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();

    ProductResponse findById(Long id);


    ProductResponse createProduct(ProductReq req);
}
