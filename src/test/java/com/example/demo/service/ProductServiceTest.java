package com.example.demo.service;

import com.example.demo.dto.ProductDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository repo;

    @InjectMocks
    private ProductServiceImpl service;

    private Product product;

    @BeforeEach
    void setup() {
        product = new Product();
        product.setId(1L);
        product.setName("Teste");
        product.setDescription("Desc");
        product.setPrice(10.0);
        product.setStock(5);
    }

    @Test
    void createShouldReturnCreated() {
        when(repo.save(any())).thenReturn(product);
        ProductDTO dto = new ProductDTO(); dto.setName("Teste"); dto.setPrice(10.0); dto.setStock(5);
        ProductDTO created = service.create(dto);
        assertNotNull(created.getId());
        verify(repo, times(1)).save(any());
    }

    @Test
    void findAllShouldReturnList() {
        when(repo.findAll()).thenReturn(List.of(product));
        var list = service.findAll();
        assertEquals(1, list.size());
    }

    @Test
    void findByIdShouldReturn() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        var dto = service.findById(1L);
        assertEquals("Teste", dto.getName());
    }

    @Test
    void findByIdShouldThrow() {
        when(repo.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.findById(2L));
    }

    @Test
    void deleteShouldCallRepo() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        service.delete(1L);
        verify(repo, times(1)).delete(any());
    }
}
