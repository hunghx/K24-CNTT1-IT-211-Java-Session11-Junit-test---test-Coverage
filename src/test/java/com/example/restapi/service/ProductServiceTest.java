package com.example.restapi.service;

import com.example.restapi.dto.ProductResponseDTO;
import com.example.restapi.entity.Product;
import com.example.restapi.mapper.ProductMapper;
import com.example.restapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @Mock
    private ProductMapper productMapper;
    @InjectMocks
    private ProductService productService;

//    @Test
    // định nghĩa phuwowng tức kiểm thu ở đây
    public void getProductById_WhenProductExists_ReturnProducts(){
        // Giả lập
        Product p = Product.builder()
                .id(1L)
                .name("Iphone 14 Pro Max")
                .description("Iphone 14 Pro Max")
                .price(3000000.0)
                .build();
        // chuẩn bi 1 kịch bản để test đúng
        when(productRepository.findById(1L)).thenReturn(Optional.of(p));
        // Thuc thi

        ProductResponseDTO p1 = productService.getProductById(1L);
        // So sánh

        assertThat(p1.getId()).isEqualTo(1L);
        assertThat(p1.getName()).isEqualTo("Iphone 14 Pro Max");

        // verify(productRepository).findById(1L);
//        verify(productRepository,times(1)).findById(1L);
    }

    @Test
    // định nghĩa phuwowng tức kiểm thu ở đây
    public void getAlProduct_WhenProductExists_ReturnProducts(){
        // Giả lập
        List<Product> list  = Arrays.asList(
                Product.builder()
                        .id(1L)
                        .name("Iphone 14 Pro Max")
                        .description("Iphone 14 Pro Max")
                        .price(3000000.0)
                        .build(),
                Product.builder()
                        .id(2L)
                        .name("Iphone 14 Pro Max")
                        .description("Iphone 14 Pro Max")
                        .price(3000000.0)
                        .build()
        );
        // chuẩn bi 1 kịch bản để test đúng
        when(productRepository.findAll()).thenReturn(list);
        // Thuc thi

       List<ProductResponseDTO> products = productService.getAllProducts();
        // So sánh

        assertThat(products.isEmpty()).isFalse();
        assertThat(products.size()).isEqualTo(2);

        // verify(productRepository).findById(1L);
//        verify(productRepository,times(1)).findById(1L);
    }

}