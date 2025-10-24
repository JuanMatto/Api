package com.example.demo.service;

import com.example.demo.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    ProductDTO create(ProductDTO dto);
    List<ProductDTO> findAll();
    ProductDTO findById(Long id);
    ProductDTO update(Long id, ProductDTO dto);
    void delete(Long id);
}
