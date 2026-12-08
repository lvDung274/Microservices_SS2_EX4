package com.example.btvn.models.mappers;


import com.example.btvn.models.dto.req.ProductReq;
import com.example.btvn.models.dto.response.ProductResponse;
import com.example.btvn.models.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponseDTO(Product entity);



    @Mapping(source = "name", target = "name")
    @Mapping(source = "stockQuantity", target = "stockQuantity")
    @Mapping(source = "sku", target = "sku")
    @Mapping(source = "importPrice", target = "importPrice")
    @Mapping(source = "sellPrice", target = "sellPrice")

    Product toEntity(ProductReq req);
}
