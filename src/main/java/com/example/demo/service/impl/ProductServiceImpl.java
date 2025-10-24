package com.example.demo.service.impl;

import com.example.demo.dto.ProductDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) { this.repo = repo; }

    private ProductDTO toDto(Product p) {
        ProductDTO d = new ProductDTO();
        d.setId(p.getId()); d.setName(p.getName()); d.setDescription(p.getDescription());
        d.setPrice(p.getPrice()); d.setStock(p.getStock()); return d;
    }

    private Product toEntity(ProductDTO d) {
        Product p = new Product();
        p.setId(d.getId()); p.setName(d.getName()); p.setDescription(d.getDescription());
        p.setPrice(d.getPrice()); p.setStock(d.getStock()); return p;
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product p = toEntity(dto);
        Product saved = repo.save(p);
        return toDto(saved);
    }

    @Override
    public List<ProductDTO> findAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public ProductDTO findById(Long id) {
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return toDto(p);
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        existing.setName(dto.getName()); existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice()); existing.setStock(dto.getStock());
        return toDto(repo.save(existing));
    }

    @Override
    public void delete(Long id) {
        Product existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        repo.delete(existing);
    }
}
