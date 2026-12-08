package com.example.btvn.models.services.impl;

import com.example.btvn.exceptions.ResourceNotFoundException;
import com.example.btvn.models.dto.req.ProductReq;
import com.example.btvn.models.dto.response.ProductResponse;
import com.example.btvn.models.entities.Product;
import com.example.btvn.models.mappers.ProductMapper;
import com.example.btvn.models.repositories.ProductRepository;
import com.example.btvn.models.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found"));
        return productMapper.toResponseDTO(product);
    }

    @Override
    public ProductResponse createProduct(ProductReq req) {
        Product product =productMapper.toEntity(req);
        product = productRepository.save(product);
        return productMapper.toResponseDTO(product);
    }
}
