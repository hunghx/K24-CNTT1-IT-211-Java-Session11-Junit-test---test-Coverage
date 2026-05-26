package com.example.restapi.repository;

import com.example.restapi.entity.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    private Product createProduct() {
        return Product.builder()
                .name("iPhone 15")
                .description("Apple iPhone 15")
                .price(999.0)
                .quantity(10)
                .sku("IP15-001")
                .category("Phone")
                .createdBy("admin")
                .updatedBy("admin")
                .build();
    }

    @Test
    @DisplayName("CREATE - Lưu Product thành công")
    void shouldSaveProductSuccessfully() {
        Product product = createProduct();

        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.getId()).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("iPhone 15");
        assertThat(savedProduct.getDescription()).isEqualTo("Apple iPhone 15");
        assertThat(savedProduct.getPrice()).isEqualTo(999.0);
        assertThat(savedProduct.getQuantity()).isEqualTo(10);
        assertThat(savedProduct.getSku()).isEqualTo("IP15-001");
        assertThat(savedProduct.getCategory()).isEqualTo("Phone");
        assertThat(savedProduct.getIsActive()).isTrue();

        assertThat(savedProduct.getCreatedAt()).isNotNull();
        assertThat(savedProduct.getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("READ - Tìm Product theo ID thành công")
    void shouldFindProductByIdSuccessfully() {
        Product savedProduct = productRepository.save(createProduct());

        Optional<Product> result = productRepository.findById(savedProduct.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(savedProduct.getId());
        assertThat(result.get().getName()).isEqualTo("iPhone 15");
        assertThat(result.get().getSku()).isEqualTo("IP15-001");
    }

    @Test
    @DisplayName("READ - Trả về empty khi ID không tồn tại")
    void shouldReturnEmptyWhenProductIdDoesNotExist() {
        Optional<Product> result = productRepository.findById(999L);

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("READ - Lấy tất cả Product")
    void shouldFindAllProductsSuccessfully() {
        Product product1 = Product.builder()
                .name("iPhone 15")
                .description("Apple phone")
                .price(999.0)
                .quantity(10)
                .sku("IP15-001")
                .category("Phone")
                .build();

        Product product2 = Product.builder()
                .name("MacBook Air")
                .description("Apple laptop")
                .price(1299.0)
                .quantity(5)
                .sku("MBA-001")
                .category("Laptop")
                .build();

        productRepository.save(product1);
        productRepository.save(product2);

        List<Product> products = productRepository.findAll();

        assertThat(products).hasSize(2);
        assertThat(products)
                .extracting(Product::getName)
                .containsExactlyInAnyOrder("iPhone 15", "MacBook Air");
    }

    @Test
    @DisplayName("UPDATE - Cập nhật Product thành công")
    void shouldUpdateProductSuccessfully() {
        Product savedProduct = productRepository.save(createProduct());

        LocalDateTimeBeforeUpdate beforeUpdate = new LocalDateTimeBeforeUpdate(
                savedProduct.getCreatedAt(),
                savedProduct.getUpdatedAt()
        );

        savedProduct.setName("iPhone 15 Pro");
        savedProduct.setPrice(1199.0);
        savedProduct.setQuantity(20);
        savedProduct.setDescription("Apple iPhone 15 Pro");
        savedProduct.setUpdatedBy("manager");

        Product updatedProduct = productRepository.saveAndFlush(savedProduct);

        assertThat(updatedProduct.getId()).isEqualTo(savedProduct.getId());
        assertThat(updatedProduct.getName()).isEqualTo("iPhone 15 Pro");
        assertThat(updatedProduct.getPrice()).isEqualTo(1199.0);
        assertThat(updatedProduct.getQuantity()).isEqualTo(20);
        assertThat(updatedProduct.getDescription()).isEqualTo("Apple iPhone 15 Pro");
        assertThat(updatedProduct.getUpdatedBy()).isEqualTo("manager");

        assertThat(updatedProduct.getCreatedAt()).isEqualTo(beforeUpdate.createdAt());
        assertThat(updatedProduct.getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("DELETE - Xóa Product theo entity thành công")
    void shouldDeleteProductSuccessfully() {
        Product savedProduct = productRepository.save(createProduct());

        productRepository.delete(savedProduct);

        Optional<Product> result = productRepository.findById(savedProduct.getId());

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("DELETE - Xóa Product theo ID thành công")
    void shouldDeleteProductByIdSuccessfully() {
        Product savedProduct = productRepository.save(createProduct());

        productRepository.deleteById(savedProduct.getId());

        Optional<Product> result = productRepository.findById(savedProduct.getId());

        assertThat(result).isEmpty();
    }

    private record LocalDateTimeBeforeUpdate(
            java.time.LocalDateTime createdAt,
            java.time.LocalDateTime updatedAt
    ) {
    }
}