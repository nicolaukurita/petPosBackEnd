package br.com.etematica.pet.service;

import br.com.etematica.pet.model.ProductModel;
import br.com.etematica.pet.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public Optional<ProductModel> findById(Integer id) {
        return productRepository.findById(id);
    }

    public Page<ProductModel> findByGtin(String gtin, Pageable pageable) {
        return productRepository.findByGtinContainingOrDescriptionContainingIgnoreCase(gtin, gtin, pageable);
    }

    public Page<ProductModel> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public ProductModel save(ProductModel product) {
        return productRepository.save(product);
    }

    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }
}