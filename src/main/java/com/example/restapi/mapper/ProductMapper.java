package com.example.restapi.mapper;

import com.example.restapi.dto.ProductRequestDTO;
import com.example.restapi.dto.ProductResponseDTO;
import com.example.restapi.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    /**
     * Convert ProductRequestDTO to Product entity
     */
    public Product toEntity(ProductRequestDTO requestDTO) {
        if (requestDTO == null) {
            return null;
        }

        Product product = new Product();
        product.setName(requestDTO.getName());
        product.setDescription(requestDTO.getDescription());
        product.setPrice(requestDTO.getPrice());
        product.setQuantity(requestDTO.getQuantity());
        product.setSku(requestDTO.getSku());
        product.setCategory(requestDTO.getCategory());
//        product.setIsActive(requestDTO.getIsActive());

        return product;
    }

    /**
     * Convert Product entity to ProductRequestDTO
     */
    public ProductRequestDTO toRequestDTO(Product entity) {
        if (entity == null) {
            return null;
        }

        ProductRequestDTO requestDTO = new ProductRequestDTO();
        requestDTO.setName(entity.getName());
        requestDTO.setDescription(entity.getDescription());
        requestDTO.setPrice(entity.getPrice());
        requestDTO.setQuantity(entity.getQuantity());
        requestDTO.setSku(entity.getSku());
        requestDTO.setCategory(entity.getCategory());
        requestDTO.setIsActive(entity.getIsActive());

        return requestDTO;
    }

    /**
     * Convert Product entity to ProductResponseDTO
     */
    public ProductResponseDTO toResponseDTO(Product entity) {

        if (entity == null) {
            System.out.println("`entity is null`");
            return null;
        }

        ProductResponseDTO responseDTO = new ProductResponseDTO();
        responseDTO.setId(entity.getId());
        responseDTO.setName(entity.getName());
        responseDTO.setDescription(entity.getDescription());
        responseDTO.setPrice(entity.getPrice());
//        responseDTO.setQuantity(entity.getQuantity());
//        responseDTO.setSku(entity.getSku());
//        responseDTO.setCategory(entity.getCategory());
//        responseDTO.setIsActive(entity.getIsActive());
//        responseDTO.setCreatedAt(entity.getCreatedAt());
//        responseDTO.setUpdatedAt(entity.getUpdatedAt());
//        responseDTO.setCreatedBy(entity.getCreatedBy());
//        responseDTO.setUpdatedBy(entity.getUpdatedBy());

        return responseDTO;
    }

    /**
     * Update entity from RequestDTO (for PUT/PATCH operations)
     */
    public void updateEntityFromDTO(ProductRequestDTO requestDTO, Product entity) {
        if (requestDTO == null || entity == null) {
            return;
        }

        entity.setName(requestDTO.getName());
        entity.setDescription(requestDTO.getDescription());
        entity.setPrice(requestDTO.getPrice());
        entity.setQuantity(requestDTO.getQuantity());
        entity.setSku(requestDTO.getSku());
        entity.setCategory(requestDTO.getCategory());
//        entity.setIsActive(requestDTO.getIsActive());
    }
}

