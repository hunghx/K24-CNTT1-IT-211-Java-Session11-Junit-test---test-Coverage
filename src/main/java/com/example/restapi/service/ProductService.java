package com.example.restapi.service;

import com.example.restapi.dto.ProductRequestDTO;
import com.example.restapi.dto.ProductResponseDTO;
import com.example.restapi.entity.Product;
import com.example.restapi.exception.ConflictException;
import com.example.restapi.exception.ResourceNotFoundException;
import com.example.restapi.mapper.ProductMapper;
import com.example.restapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductResponseDTO> getAllProducts() {
        log.debug("Fetching all products");
        return productRepository.findAll().stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);
        Optional<Product> op = productRepository.findById(id);
        if (op.isPresent()){
            return productMapper.toResponseDTO(op.get());
        }
        throw new ResourceNotFoundException("Product not found with id: " + id);
    }

    public List<ProductResponseDTO> searchProducts(String name) {
        log.debug("Searching products with name: {}", name);
        return productRepository.findByNameContainingIgnoreCase(name).stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<ProductResponseDTO> getProductsByCategory(String category) {
        log.debug("Fetching products by category: {}", category);
        return productRepository.findByCategory(category).stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<ProductResponseDTO> getActiveProducts() {
        log.debug("Fetching active products");
        return productRepository.findByIsActiveTrue().stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        log.debug("Creating new product: {}", productRequestDTO.getName());
        
        // Check if SKU already exists
        if (productRequestDTO.getSku() != null && !productRequestDTO.getSku().trim().isEmpty()) {
            Optional<Product> existingSku = productRepository.findBySku(productRequestDTO.getSku());
            if (existingSku.isPresent()) {
                log.warn("Product with SKU {} already exists", productRequestDTO.getSku());
                throw new ConflictException("Product with SKU '" + productRequestDTO.getSku() + "' already exists");
            }
        }

        Product product = productMapper.toEntity(productRequestDTO);
        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with id: {}", savedProduct.getId());
        return productMapper.toResponseDTO(savedProduct);
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {
        log.debug("Updating product with id: {}", id);
        
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found with id: {}", id);
                    return new ResourceNotFoundException("Product not found with id: " + id);
                });

        // Check if SKU conflicts with another product
        if (productRequestDTO.getSku() != null && !productRequestDTO.getSku().trim().isEmpty()) {
            Optional<Product> existingSku = productRepository.findBySku(productRequestDTO.getSku());
            if (existingSku.isPresent() && !existingSku.get().getId().equals(id)) {
                log.warn("Product with SKU {} already exists", productRequestDTO.getSku());
                throw new ConflictException("Product with SKU '" + productRequestDTO.getSku() + "' already exists");
            }
        }

        productMapper.updateEntityFromDTO(productRequestDTO, product);
        Product updatedProduct = productRepository.save(product);
        log.info("Product updated successfully with id: {}", id);
        return productMapper.toResponseDTO(updatedProduct);
    }

    public void deleteProduct(Long id) {
        log.debug("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            log.warn("Product not found with id: {}", id);
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
        log.info("Product deleted successfully with id: {}", id);
    }

    public ProductResponseDTO deactivateProduct(Long id) {
        log.debug("Deactivating product with id: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found with id: {}", id);
                    return new ResourceNotFoundException("Product not found with id: " + id);
                });
        
//        product.setIsActive(false);
        Product updatedProduct = productRepository.save(product);
        log.info("Product deactivated successfully with id: {}", id);
        return productMapper.toResponseDTO(updatedProduct);
    }

    public ProductResponseDTO getProductBySku(String sku) {
        log.debug("Fetching product with sku: {}", sku);
        return productRepository.findBySku(sku)
                .map(productMapper::toResponseDTO)
                .orElseThrow(() -> {
                    log.warn("Product not found with sku: {}", sku);
                    return new ResourceNotFoundException("Product not found with sku: " + sku);
                });
    }

}

